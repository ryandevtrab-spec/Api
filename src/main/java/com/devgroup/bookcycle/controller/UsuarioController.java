package com.devgroup.bookcycle.controller;

import com.devgroup.bookcycle.dto.usuarioDTO.VendedorResponse;
import com.devgroup.bookcycle.dto.usuarioDTO.usuarioRequest.LoginRequestDTO;
import com.devgroup.bookcycle.dto.usuarioDTO.viaCep.CepRequestDto;
import com.devgroup.bookcycle.dto.usuarioDTO.viaCep.EnderecoResponseDto;
import com.devgroup.bookcycle.dto.usuarioDTO.usuarioResponse.UsuarioResponseDTO;
import com.devgroup.bookcycle.model.users.EmpresaModel;
import com.devgroup.bookcycle.model.users.PessoaFisicaModel;
import com.devgroup.bookcycle.model.users.SuporteModel;
import com.devgroup.bookcycle.model.users.UsuarioModel;
import com.devgroup.bookcycle.service.CloudinaryService;
import com.devgroup.bookcycle.service.UsuarioService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private CloudinaryService cloudinaryService;


    //____________________________________________________________________________________________________
    //____________________________________________________________________________________________________
    @PostMapping(value = "/empresa", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<UsuarioResponseDTO> cadastrarEmpresa(
            @ModelAttribute EmpresaModel empresa,
            @RequestParam("arquivoImagem") MultipartFile arquivoImagem)
            throws IOException {

        String urlImagem = cloudinaryService.uploadFile(arquivoImagem);
        empresa.setImagem_perfil(urlImagem);

        UsuarioResponseDTO empresaSalva = usuarioService.salvarEmpresa(empresa);
        return ResponseEntity.status(HttpStatus.CREATED).body(empresaSalva);
    }
    //____________________________________________________________________________________________________
    //____________________________________________________________________________________________________
    @PostMapping(value = "/pessoaFisica", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<UsuarioResponseDTO> cadastrarPessoaFisica(
            @ModelAttribute PessoaFisicaModel pessoaFisica,
            @RequestParam("arquivoImagem") MultipartFile arquivoImagem)
            throws IOException {

        // 1. Faz o upload da imagem para o Cloudinary
        String urlImagem = cloudinaryService.uploadFile(arquivoImagem);
        // 2. Salva a URL retornada (String) no modelo
        pessoaFisica.setImagem_perfil(urlImagem);

        UsuarioResponseDTO pessoaSalva = usuarioService.salvarPessoaFisica(pessoaFisica);
                return ResponseEntity.status(HttpStatus.CREATED).body(pessoaSalva);
    }

    @PostMapping(value = "/cadastrarSuporte",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<UsuarioResponseDTO>cadastrarSuporte(
            @ModelAttribute SuporteModel suporte,
            @RequestParam("arquivoImagem") MultipartFile arquivoImagem)
            throws IOException {
        String urlImagem = cloudinaryService.uploadFile(arquivoImagem);
        suporte.setImagem_perfil(urlImagem);

        UsuarioResponseDTO responseDTO = usuarioService.cadastrarSuporte(suporte);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
    //____________________________________________________________________________________________________
    //____________________________________________________________________________________________________
    @PostMapping("/consultar-cep")
    public ResponseEntity<EnderecoResponseDto> consultarCep(
            @RequestBody CepRequestDto request) {

        EnderecoResponseDto endereco =
                usuarioService.consultarCep(request.getCep());

        return ResponseEntity.ok(endereco);
    }
    //____________________________________________________________________________________________________
    //____________________________________________________________________________________________________

    @PostMapping("/realizarLogin")
    public ResponseEntity<UsuarioResponseDTO>realizarLogin(@RequestBody LoginRequestDTO request) {
        UsuarioResponseDTO responseDTO = usuarioService.realizarLogin(request);
        return ResponseEntity.status(HttpStatus.OK).body(responseDTO);
    }
    @GetMapping("/buscarTodosUsuarios")
    public ResponseEntity<List<UsuarioModel>> buscarTodosUsuarios() {
        List<UsuarioModel> usuarios = usuarioService.buscarTodosUsuarios();
        return ResponseEntity.ok(usuarios);
    }
    @GetMapping("/buscarUsuarioPorId/{id}")
    public ResponseEntity<?> buscarUsuarioPorId(@PathVariable Integer id) {
        VendedorResponse usuario = usuarioService.buscarUsuarioPorId(id);
        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}