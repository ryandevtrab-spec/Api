package com.devgroup.bookcycle.service;

import com.devgroup.bookcycle.dto.*;
import com.devgroup.bookcycle.model.ChamadoModel;
import com.devgroup.bookcycle.model.NotificacaoModel;
import com.devgroup.bookcycle.model.PagamentoModel;
import com.devgroup.bookcycle.model.PedidoModel;
import com.devgroup.bookcycle.model.users.AnexoVisualModel;
import com.devgroup.bookcycle.model.users.SuporteModel;
import com.devgroup.bookcycle.model.users.UsuarioModel;
import com.devgroup.bookcycle.repository.ChamadoRepository;
import com.devgroup.bookcycle.repository.NotificacaoRepository;
import com.devgroup.bookcycle.repository.PedidoRepository;
import com.devgroup.bookcycle.repository.users.SuporteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChamadoService {

    @Autowired
    private ChamadoRepository chamadoRepository;

    @Autowired
    private SuporteRepository suporteRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private NotificacaoRepository notificacaoRepository;

    @Autowired
    private CloudinaryService cloudinaryService;

    public List<ChamadoResponseDTO> buscarTodosOsChamados() {
        return chamadoRepository.findAllComAnexos()
                .stream()
                .map(ChamadoResponseDTO::new)
                .collect(Collectors.toList());
    }

    public ChamadoResponseDTO criarChamado(ChamadoRequestDTO dto) {
        // Suporte agora é opcional, aguardando alguém assumir o chamado
        SuporteModel suporte = null;
        if (dto.getIdSuporte() != null) {
            suporte = suporteRepository.findById(dto.getIdSuporte())
                    .orElseThrow(() -> new RuntimeException("Suporte não encontrado com ID: " + dto.getIdSuporte()));
        }

        PedidoModel pedido = null;
        if (dto.getIdPedido() != null) {
            pedido = pedidoRepository.findById(dto.getIdPedido())
                    .orElseThrow(() -> new RuntimeException("Pedido não encontrado com ID: " + dto.getIdPedido()));
        }

        ChamadoModel novoChamado = new ChamadoModel();
        novoChamado.setSuporte(suporte); // Salvará como null se não for enviado
        novoChamado.setPedido(pedido);
        novoChamado.setTipoSolicitacao(dto.getTipoSolicitacao());
        novoChamado.setDescricao(dto.getDescricao());
        novoChamado.setPrioridade(dto.getPrioridade());

        novoChamado.setStatus("ABERTO");
        novoChamado.setDataAbertura(LocalDate.now());

        // Processa as imagens enviadas via multipart
        if (dto.getImagens() != null && !dto.getImagens().isEmpty()) {
            for (MultipartFile file : dto.getImagens()) {
                if (!file.isEmpty()) {
                    try {
                        // Faz o upload para o Cloudinary e pega a URL
                        String urlImagemCloudinary = cloudinaryService.uploadFile(file);

                        // Cria o anexo com a URL segura
                        AnexoVisualModel anexo = new AnexoVisualModel();
                        anexo.setImagem(urlImagemCloudinary);
                        anexo.setChamado(novoChamado);

                        novoChamado.getAnexos().add(anexo);
                    } catch (IOException e) {
                        throw new RuntimeException("Erro ao fazer upload da imagem para o Cloudinary: " + e.getMessage());
                    }
                }
            }
        }

        // Salva no banco e já retorna convertido para DTO
        ChamadoModel chamadoSalvo = chamadoRepository.save(novoChamado);
        return new ChamadoResponseDTO(chamadoSalvo);
    }
    @Transactional
    public ChamadoModel atenderChamado(Integer idChamado, Integer idSuporte) {
        // 1. Busca o chamado pelo ID
        ChamadoModel chamado = chamadoRepository.findById(idChamado)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Chamado não encontrado."));

        // 2. Busca o atendente (suporte) pelo ID
        SuporteModel suporte = suporteRepository.findById(idSuporte)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Atendente não encontrado."));

        // 3. Verifica se já está em andamento ou finalizado (Opcional, mas recomendado)
        if ("EM_ANDAMENTO".equals(chamado.getStatus()) || "CONCLUIDO".equals(chamado.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Este chamado já está em atendimento ou finalizado.");
        }

        // 4. Associa o suporte e atualiza o status
        chamado.setSuporte(suporte);
        chamado.setStatus("EM_ANDAMENTO");

        // 5. Salva e retorna o chamado atualizado
        return chamadoRepository.save(chamado);
    }
    @Transactional
    public NotificacaoResponseDto resolverChamado(Integer idChamado, ResolucaoChamadoDTO dto) {
        // 1. Busca o chamado
        ChamadoModel chamado = chamadoRepository.findById(idChamado)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Chamado não encontrado."));

        if (chamado.getSuporte() == null || chamado.getPedido() == null || chamado.getPedido().getUsuario() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Dados inválidos no chamado para gerar notificação.");
        }

        // 2. Atualiza o chamado
        chamado.setStatus("CONCLUIDO");
        chamado.setDataFechamento(LocalDate.now());

        // 3. Cria a notificação
        NotificacaoModel notificacao = new NotificacaoModel();
        notificacao.setRemetente(chamado.getSuporte());
        notificacao.setDestinatario(chamado.getPedido().getUsuario());
        notificacao.setTexto("Seu chamado #" + idChamado + " foi resolvido. Resposta do suporte: " + dto.textoResolucao());
        // dataEnvio é preenchida automaticamente pelo @CreationTimestamp ao salvar

        // 4. Salva no banco (salva primeiro para gerar o ID da notificação)
        notificacao = notificacaoRepository.save(notificacao);
        chamadoRepository.save(chamado);

        // 5. Converte para o DTO desejado
        RemetenteDto remetenteDto = new RemetenteDto(
                notificacao.getRemetente().getId_usuario(),
                notificacao.getRemetente().getNome_usuario(),
                notificacao.getRemetente().getImagem_perfil(),
                notificacao.getRemetente().getEmail()
        );

        return new NotificacaoResponseDto(
                notificacao.getIdNotificacao(),
                remetenteDto,
                notificacao.getTexto(),
                notificacao.getDataEnvio() != null ? notificacao.getDataEnvio() : LocalDate.now()
        );
    }
    public ChamadoDetalhesResponseDTO buscarDetalhesChamado(Integer idChamado) {
        ChamadoModel chamado = chamadoRepository.findById(idChamado)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado não encontrado."));

        PedidoModel pedido = chamado.getPedido();
        if (pedido == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Este chamado não está vinculado a um pedido.");
        }

        // 1. Dados do Cliente (Comprador)
        UsuarioModel clienteModel = pedido.getUsuario();
        UsuarioResumoDTO cliente = new UsuarioResumoDTO(
                clienteModel.getNome_usuario(),
                clienteModel.getImagem_perfil()
        );

        // 2. Dados dos Livros
        List<LivroResumoDTO> livros = pedido.getLivros().stream()
                .map(livro -> new LivroResumoDTO(livro.getTitulo(), livro.getPreco()))
                .toList();

        // 3. Dados do Vendedor
        // Assume que todos os livros do pedido pertencem ao mesmo vendedor.
        // Pega o usuário vinculado ao primeiro livro da lista.
        UsuarioResumoDTO vendedor = null;
        if (pedido.getLivros() != null && !pedido.getLivros().isEmpty()) {
            UsuarioModel vendedorModel = pedido.getLivros().get(0).getUsuario_model();
            vendedor = new UsuarioResumoDTO(
                    vendedorModel.getNome_usuario(),
                    vendedorModel.getImagem_perfil()
            );
        }

        // 4. Dados do Pagamento
        PagamentoModel pagamento = pedido.getPagamento();
        String formaPagamento = pagamento != null ? pagamento.getMetodo() : "Não informado";
        Integer parcelas = pagamento != null ? pagamento.getParcela() : 0;
        Double valorTotal = pagamento != null ? pagamento.getValor() : 0.0;

        // 5. Monta o DTO final
        return new ChamadoDetalhesResponseDTO(
                cliente,
                vendedor,
                livros,
                pedido.getStatus_pedido(),
                pedido.getData_compra(),
                formaPagamento,
                parcelas,
                valorTotal
        );
    }
}