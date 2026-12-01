package com.devgroup.bookcycle.service;

import com.devgroup.bookcycle.dto.usuarioDTO.VendedorResponse;
import com.devgroup.bookcycle.dto.usuarioDTO.usuarioRequest.LoginRequestDTO;
import com.devgroup.bookcycle.dto.usuarioDTO.viaCep.EnderecoResponseDto;
import com.devgroup.bookcycle.dto.usuarioDTO.viaCep.ViaCepResponseDto;
import com.devgroup.bookcycle.dto.usuarioDTO.usuarioResponse.UsuarioResponseDTO;
import com.devgroup.bookcycle.exception.MyException;
import com.devgroup.bookcycle.model.users.EmpresaModel;
import com.devgroup.bookcycle.model.users.PessoaFisicaModel;
import com.devgroup.bookcycle.model.users.SuporteModel;
import com.devgroup.bookcycle.model.users.UsuarioModel;
import com.devgroup.bookcycle.repository.users.EmpresaRepository;
import com.devgroup.bookcycle.repository.users.PessoaFisicaRepository;
import com.devgroup.bookcycle.repository.users.SuporteRepository;
import com.devgroup.bookcycle.repository.users.UsuarioRepository;
import com.devgroup.bookcycle.util.Validacao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private PessoaFisicaRepository pessoaFisicaRepository;
    @Autowired
    private EmpresaRepository empresaRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private SuporteRepository suporteRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    private StringBuilder stringBuilder = new StringBuilder();

    private UsuarioResponseDTO usuarioResponseDTO = new UsuarioResponseDTO();
    //____________________________________________________________________________________________________
    //____________________________________________________________________________________________________

    public UsuarioResponseDTO salvarPessoaFisica(PessoaFisicaModel pessoaFisica) {
        stringBuilder.setLength(0);

        if(!Validacao.isValid(pessoaFisica.getEmail())){
            stringBuilder.append("Email Inválido\n");
        }
        if (!Validacao.isValidCPF(pessoaFisica.getCpf())) {
            stringBuilder.append("CPF INVÁLIDO\n");
        }
        if (usuarioRepository.existsByCpf(pessoaFisica.getCpf())) {
            stringBuilder.append("CPF EM USO\n");
        }
        if(!Validacao.isSenhaForte(pessoaFisica.getSenha())) {
            stringBuilder.append("SENHA FRACA\n");
        }
        if (Validacao.idadeValida(pessoaFisica.getData_nascimento())==1){
            stringBuilder.append("DATA FUTURA\n");
        }
        if(Validacao.idadeValida(pessoaFisica.getData_nascimento())==2){
            stringBuilder.append("MENOR DE IDADE\n");
        }
        if (usuarioRepository.existsByEmail(pessoaFisica.getEmail())) {
            stringBuilder.append("E-MAIL EM USO");
        }
        if(stringBuilder.length() > 0){
            throw new MyException(stringBuilder.toString());
        }
        pessoaFisica.setData_cadastro(LocalDate.now());
        pessoaFisica.setSenha(passwordEncoder.encode(pessoaFisica.getSenha()));

        PessoaFisicaModel p2 = pessoaFisicaRepository.save(pessoaFisica);
        usuarioResponseDTO.setId_usuario(p2.getId_usuario());
        usuarioResponseDTO.setEmail(pessoaFisica.getEmail());
        return usuarioResponseDTO;
    }
    //____________________________________________________________________________________________________
    //____________________________________________________________________________________________________
    public UsuarioResponseDTO salvarEmpresa(EmpresaModel empresaModel) {

        stringBuilder.setLength(0);

        if(!Validacao.isValid(empresaModel.getEmail())){
            stringBuilder.append("Email Inválido\n");
        }
        if (!Validacao.isValidCnpj(empresaModel.getCnpj())) {
            stringBuilder.append("CNPJ Inválido\n");
        }
        if (usuarioRepository.existsByCnpj(empresaModel.getCnpj())) {
            stringBuilder.append("CNPJ EM USO\n");
        }
        if(!Validacao.isSenhaForte(empresaModel.getSenha())) {
            stringBuilder.append("SENHA FRACA\n");
        }
        if (Validacao.idadeValida(empresaModel.getData_fundacao())==1){
            stringBuilder.append("DATA FUTURA\n");
        }
        if (usuarioRepository.existsByEmail(empresaModel.getEmail())) {
            stringBuilder.append("E-MAIL EM USO");
        }
        if(stringBuilder.length() > 0){
            throw new MyException(stringBuilder.toString());
        }
        empresaModel.setData_cadastro(LocalDate.now());
        empresaModel.setSenha(passwordEncoder.encode(empresaModel.getSenha()));

        EmpresaModel e2 = empresaRepository.save(empresaModel);
        usuarioResponseDTO.setId_usuario(e2.getId_usuario());
        usuarioResponseDTO.setEmail(empresaModel.getEmail());

        return usuarioResponseDTO;
    }
    //____________________________________________________________________________________________________
    //____________________________________________________________________________________________________
    //____________________________________________________________________________________________________
    //____________________________________________________________________________________________________
    public UsuarioResponseDTO cadastrarSuporte(SuporteModel suporteModel) {

        stringBuilder.setLength(0);

        // Validações básicas (ajuste conforme a necessidade do Suporte)
        if (!Validacao.isValid(suporteModel.getEmail())) {
            stringBuilder.append("Email Inválido\n");
        }
        if (!Validacao.isSenhaForte(suporteModel.getSenha())) {
            stringBuilder.append("SENHA FRACA\n");
        }
        if (usuarioRepository.existsByEmail(suporteModel.getEmail())) {
            stringBuilder.append("E-MAIL EM USO\n");
        }

        // Dispara exceção se houver erros
        if (stringBuilder.length() > 0) {
            throw new MyException(stringBuilder.toString());
        }

        // Configura data de cadastro e criptografa a senha
        suporteModel.setData_cadastro(LocalDate.now());
        suporteModel.setSenha(passwordEncoder.encode(suporteModel.getSenha()));

        // Salva no banco de dados
        SuporteModel suporteSalvo = suporteRepository.save(suporteModel);

        // Prepara o DTO de resposta
        usuarioResponseDTO.setId_usuario(suporteSalvo.getId_usuario());
        usuarioResponseDTO.setEmail(suporteSalvo.getEmail());


        return usuarioResponseDTO;
    }
    /*CONSULTAR O CEP*/
    public EnderecoResponseDto consultarCep(String cep) {
        // Remove caracteres especiais caso venha com máscara (ex: traços ou pontos)
        String cepLimpo = cep.replaceAll("\\D", "");

        String url = "https://viacep.com.br/ws/" + cepLimpo + "/json/";

        RestTemplate restTemplate = new RestTemplate();
        ViaCepResponseDto viaCepResponse = restTemplate.getForObject(url, ViaCepResponseDto.class);

        if (viaCepResponse == null || viaCepResponse.getCep() == null) {
            throw new RuntimeException("CEP não encontrado.");
        }

        // Mapeia os dados do ViaCEP para o nosso DTO de resposta
        return new EnderecoResponseDto(
                viaCepResponse.getCep(),
                viaCepResponse.getLogradouro(),
                viaCepResponse.getBairro(),
                viaCepResponse.getLocalidade(),
                viaCepResponse.getUf()
        );
    }
    //____________________________________________________________________________________________________
    //____________________________________________________________________________________________________
    public List<UsuarioModel> buscarTodosUsuarios(){
        List <UsuarioModel> usuarios = usuarioRepository.findAll();
        return usuarios;
    }

    public UsuarioResponseDTO realizarLogin(LoginRequestDTO request) {

        UsuarioModel response = usuarioRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new MyException("EMAIL OU SENHA INCORRETOS")
                );
        if (!passwordEncoder.matches(request.getSenha(), response.getSenha())) {
            throw new MyException("EMAIL OU SENHA INCORRETOS");
        }else {

            usuarioResponseDTO.setId_usuario(response.getId_usuario());
            usuarioResponseDTO.setNome_usuario(response.getNome_usuario());
            usuarioResponseDTO.setImagem_perfil(response.getImagem_perfil());
            usuarioResponseDTO.setEmail(response.getEmail());

        }
        return  usuarioResponseDTO;
    }

    public VendedorResponse buscarUsuarioPorId(Integer id) {

        return usuarioRepository.findById(id)
                .map(usuario -> new VendedorResponse(
                        usuario.getId_usuario(),
                        usuario.getNome_usuario(),
                        usuario.getEmail(),
                        usuario.getImagem_perfil(),
                        usuario.getTelefone()
                ))
                .orElse(null);
    }
}