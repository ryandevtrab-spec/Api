package com.devgroup.bookcycle.service;

import com.devgroup.bookcycle.dto.AvaliacaoRequestDto;
import com.devgroup.bookcycle.dto.AvaliacaoResponseDto;
import com.devgroup.bookcycle.dto.pagamento.PagamentoRequestDto;
import com.devgroup.bookcycle.dto.pagamento.PagamentoResponseDto;
import com.devgroup.bookcycle.model.AvaliacaoModel;
import com.devgroup.bookcycle.model.PagamentoModel;
import com.devgroup.bookcycle.model.PedidoModel;
import com.devgroup.bookcycle.repository.AvaliacaoRepository;
import com.devgroup.bookcycle.repository.PagamentoRepository;
import com.devgroup.bookcycle.repository.PedidoRepository;
import com.devgroup.bookcycle.repository.users.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PagamentoService {

    @Autowired
    private PagamentoRepository pagamentoRepository;
    @Autowired
    private AvaliacaoRepository avaliacaoRepository;
    @Autowired
    private PedidoRepository pedidoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private FiltroPalavraoService filtroPalavraoService;

    public PagamentoResponseDto processarPagamento(PagamentoRequestDto dto) {
        // 1. Buscar o pedido no banco
        PedidoModel pedido = pedidoRepository.findById(dto.getIdPedido())
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        // 2. Criar e popular a entidade Pagamento
        PagamentoModel pagamento = new PagamentoModel();
        pagamento.setIdPedido(dto.getIdPedido());
        pagamento.setValor(dto.getValor());
        pagamento.setMetodo(dto.getMetodo());
        pagamento.setParcela(dto.getParcela());
        pagamento.setDataPagamento(LocalDate.now());

        // 3. Salva o pagamento no banco
        PagamentoModel pagamentoSalvo = pagamentoRepository.save(pagamento);

        // 4. Atualiza o status e vincula o pagamento ao Pedido
        pedido.setStatus_pedido("PAGO");
        pedido.setPagamento(pagamentoSalvo);

        // Salva o pedido. O saveAndFlush garante que se o banco gerou
        // a chave_entrega agora via trigger, ela seja atualizada na entidade.
        pedido = pedidoRepository.save(pedido);

        // 5. Montar a resposta com a chave_entrega do pedido
        PagamentoResponseDto response = new PagamentoResponseDto();
        response.setIdPedido(pagamentoSalvo.getIdPedido());
        response.setValor(pagamentoSalvo.getValor());
        response.setMetodo(pagamentoSalvo.getMetodo());
        response.setParcela(pagamentoSalvo.getParcela());
        response.setChave_entrega(pedido.getChave_entrega()); // Extrai a chave do pedido

        return response;
    }

    public AvaliacaoResponseDto criarAvaliacao(AvaliacaoRequestDto dto) {
        // Validações básicas
        if (dto.getNota() < 1 || dto.getNota() > 5) {
            throw new IllegalArgumentException("A nota deve estar entre 1 e 5.");
        }
        if (dto.getIdUsuarioRemetente().equals(dto.getIdUsuarioDestinatario())) {
            throw new IllegalArgumentException("Um usuário não pode avaliar a si mesmo.");
        }

        // Criar e popular a entidade
        AvaliacaoModel avaliacao = new AvaliacaoModel();
        avaliacao.setIdUsuarioRemetente(dto.getIdUsuarioRemetente());
        avaliacao.setIdUsuarioDestinatario(dto.getIdUsuarioDestinatario());
        avaliacao.setNota(dto.getNota());
        String comentarioFiltrado = filtroPalavraoService.mascararTexto(dto.getComentario());
        avaliacao.setComentario(comentarioFiltrado);
        avaliacao.setDataAvaliacao(LocalDate.now());

        // Salvar no banco
        AvaliacaoModel avaliacaoSalva = avaliacaoRepository.save(avaliacao);

        // Montar a resposta
        AvaliacaoResponseDto response = new AvaliacaoResponseDto();
        response.setIdAvaliacao(avaliacaoSalva.getIdAvaliacao());
        response.setIdUsuarioRemetente(avaliacaoSalva.getIdUsuarioRemetente());
        response.setIdUsuarioDestinatario(avaliacaoSalva.getIdUsuarioDestinatario());
        response.setNota(avaliacaoSalva.getNota());
        response.setComentario(avaliacaoSalva.getComentario());
        response.setDataAvaliacao(avaliacaoSalva.getDataAvaliacao());

        return response;
    }
    public List<AvaliacaoResponseDto> buscarAvaliacoesPorUsuario(Integer idUsuario) {
        List<AvaliacaoModel> avaliacoes = avaliacaoRepository.findByIdUsuarioDestinatario(idUsuario);

        return avaliacoes.stream().map(avaliacao -> {
            AvaliacaoResponseDto dto = new AvaliacaoResponseDto();
            dto.setIdAvaliacao(avaliacao.getIdAvaliacao());
            dto.setIdUsuarioRemetente(avaliacao.getIdUsuarioRemetente());
            dto.setIdUsuarioDestinatario(avaliacao.getIdUsuarioDestinatario());
            dto.setNota(avaliacao.getNota());
            dto.setComentario(avaliacao.getComentario());
            dto.setDataAvaliacao(avaliacao.getDataAvaliacao());

            // NOVO: Busca os dados do remetente e adiciona ao DTO
            usuarioRepository.findById(avaliacao.getIdUsuarioRemetente()).ifPresent(usuario -> {
                dto.setNomeRemetente(usuario.getNome_usuario());
                dto.setImagemRemetente(usuario.getImagem_perfil());
                dto.setEmailRemetente(usuario.getEmail());
            });

            return dto;
        }).collect(Collectors.toList());
    }
}