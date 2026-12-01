package com.devgroup.bookcycle.service;

import com.devgroup.bookcycle.dto.pedido.*;
import com.devgroup.bookcycle.model.LocalEntregaModel;
import com.devgroup.bookcycle.model.PedidoModel;
import com.devgroup.bookcycle.model.books.LivroModel;
import com.devgroup.bookcycle.model.users.UsuarioModel;
import com.devgroup.bookcycle.repository.PedidoRepository;
import com.devgroup.bookcycle.repository.book.LivroRepository;
import com.devgroup.bookcycle.repository.users.UsuarioRepository;
import com.devgroup.bookcycle.util.security.ChaveEntrega;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PedidoService {
    @Autowired
    private LivroRepository livroRepository;
    @Autowired
    private PedidoRepository pedidoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Transactional
    public PedidoResponseDTO criarPedido(PedidoRequestDTO dto) {

        UsuarioModel usuario = usuarioRepository.findById(dto.idUsuario())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com ID: " + dto.idUsuario()));

        List<LivroModel> livros = livroRepository.findAllById(dto.idLivros());
        if (livros.isEmpty()) {
            throw new RuntimeException("Nenhum livro encontrado com os IDs fornecidos.");
        }

        PedidoModel pedido = new PedidoModel();
        pedido.setUsuario(usuario);
        pedido.setData_compra(LocalDate.now());
        pedido.setStatus_pedido("PENDENTE");


        ChaveEntrega chaveEntrega = new ChaveEntrega();
        pedido.setChave_entrega(chaveEntrega.gerarCodigoAlfanumerico(5));
        pedido.setLivros(livros);

        LocalEntregaModel entrega = new LocalEntregaModel();
        entrega.setCep(dto.cep());
        entrega.setRua(dto.rua());
        entrega.setNumero(dto.numero());
        entrega.setBairro(dto.bairro());
        entrega.setCidade(dto.cidade());
        entrega.setEstado(dto.estado());
        entrega.setDataEntrega(dto.dataEntrega());
        entrega.setHoraEntrega(dto.horaEntrega());

        entrega.setPedido(pedido);
        pedido.setLocalEntrega(entrega);

        PedidoModel pedidoSalvo = pedidoRepository.save(pedido);

        // Retorna apenas o DTO limpo (sem livros e sem chave_entrega)
        return new PedidoResponseDTO(
                pedidoSalvo.getId_pedido(),
                pedidoSalvo.getData_compra(),
                pedidoSalvo.getStatus_pedido()
        );
    }

    public List<PedidoDTO> buscarPedidosDoUsuario(Integer idUsuario) {
        List<PedidoModel> pedidos = pedidoRepository.findByUsuarioId(idUsuario);

        return pedidos.stream().map(pedido -> {

            // 1. Mapear os Livros
            List<LivroPedidoDTO> livrosDTO = pedido.getLivros().stream().map(livro -> {
                // Pega a primeira imagem da lista, se existir
                String urlImagem = (livro.getImagem() != null && !livro.getImagem().isEmpty())
                        ? livro.getImagem().get(0).getImagem()
                        : null;

                return new LivroPedidoDTO(
                        livro.getId_livro(),
                        livro.getTitulo(),
                        livro.getPreco(),
                        urlImagem
                );
            }).collect(Collectors.toList());

            // 2. Mapear o Endereço de Entrega
            LocalEntregaModel local = pedido.getLocalEntrega();
            EnderecoEntregaDTO enderecoDTO = null;

            if (local != null) {
                enderecoDTO = new EnderecoEntregaDTO(
                        local.getCep(),
                        local.getRua(),
                        local.getNumero(),
                        local.getBairro(),
                        local.getCidade(),
                        local.getEstado(),
                        local.getDataEntrega(),
                        local.getHoraEntrega()
                );
            }

            // 3. Retornar o DTO principal
            return new PedidoDTO(
                    pedido.getUsuario().getId_usuario(),
                    pedido.getId_pedido(),
                    pedido.getData_compra(),
                    pedido.getStatus_pedido(),
                    livrosDTO,
                    enderecoDTO,
                    0,
                    ""
            );

        }).collect(Collectors.toList());
    }
    //-------------------------------------------------------------------------------------
    //-------------------------------------------------------------------------------------
    public List<PedidoDTO> buscarPedidosDosMeusLivros(Integer idUsuario) {
        // Busca os pedidos que contêm pelo menos um livro deste usuário
        List<PedidoModel> pedidos = pedidoRepository.findPedidosContendoMeusLivros(idUsuario);

        return pedidos.stream().map(pedido -> {

            // 1. Mapear apenas os livros que pertencem a este usuário
            List<LivroPedidoDTO> livrosDTO = pedido.getLivros().stream()
                    // Filtra para pegar só os livros que o 'idUsuario' é dono
                    .filter(livro -> livro.getUsuario_model().getId_usuario().equals(idUsuario))
                    .map(livro -> {
                        String urlImagem = (livro.getImagem() != null && !livro.getImagem().isEmpty())
                                ? livro.getImagem().get(0).getImagem()
                                : null;

                        return new LivroPedidoDTO(
                                livro.getId_livro(),
                                livro.getTitulo(),
                                livro.getPreco(),
                                urlImagem
                        );
                    }).collect(Collectors.toList());

            // 2. Mapear o Endereço de Entrega (para onde você deve enviar)
            LocalEntregaModel local = pedido.getLocalEntrega();
            EnderecoEntregaDTO enderecoDTO = null;

            if (local != null) {
                enderecoDTO = new EnderecoEntregaDTO(
                        local.getCep(),
                        local.getRua(),
                        local.getNumero(),
                        local.getBairro(),
                        local.getCidade(),
                        local.getEstado(),
                        local.getDataEntrega(),
                        local.getHoraEntrega()
                );
            }

            // 3. Retornar o DTO principal
            // O idCliente aqui será o ID de quem comprou, o que é útil para você
            return new PedidoDTO(
                    pedido.getUsuario().getId_usuario(),
                    pedido.getId_pedido(),
                    pedido.getData_compra(),
                    pedido.getStatus_pedido(),
                    livrosDTO,
                    enderecoDTO,
                    0,
                    ""
            );

        }).collect(Collectors.toList());
    }
    public void cancelarPedido(Integer idPedido, Integer idUsuario) {
        // Busca o pedido no banco de dados
        PedidoModel pedido = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado."));

        // Valida se o usuário que está tentando cancelar é o dono do pedido
        if (!pedido.getUsuario().getId_usuario().equals(idUsuario)) {
            throw new RuntimeException("Você não tem permissão para cancelar este pedido.");
        }

        // Valida se o pedido já não foi cancelado antes
        if ("CANCELADO".equalsIgnoreCase(pedido.getStatus_pedido()) || "RECUSADO".equalsIgnoreCase(pedido.getStatus_pedido())) {
            throw new RuntimeException("Este pedido já encontra-se cancelado.");
        }

        // Atualiza o status e salva no banco
        pedido.setStatus_pedido("CANCELADO");
        pedidoRepository.save(pedido);
    }

    public void aceitarPedido(Integer idPedido, Integer idVendedor) {
        // 1. Busca o pedido no banco de dados
        PedidoModel pedido = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado."));

        // 2. Valida se o usuário que está aceitando é dono de pelo menos um livro no pedido
        boolean isVendedorDoPedido = pedido.getLivros().stream()
                .anyMatch(livro -> livro.getUsuario_model().getId_usuario().equals(idVendedor));

        if (!isVendedorDoPedido) {
            throw new RuntimeException("Você não tem permissão para aceitar este pedido.");
        }

        // 3. (Opcional) Valida se o pedido não foi cancelado ou recusado antes de aceitar
        if ("CANCELADO".equalsIgnoreCase(pedido.getStatus_pedido()) || "RECUSADO".equalsIgnoreCase(pedido.getStatus_pedido())) {
            throw new RuntimeException("Não é possível aceitar um pedido que já foi cancelado ou recusado.");
        }

        // 4. Atualiza o status e salva no banco
        pedido.setStatus_pedido("PAGAMENTO PENDENTE");
        pedidoRepository.save(pedido);
    }
    public void recusarPedido(Integer idPedido, Integer idVendedor) {
        // Busca o pedido no banco de dados
        PedidoModel pedido = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado."));

        // Valida se o usuário que está recusando é dono de pelo menos um livro no pedido
        boolean isVendedorDoPedido = pedido.getLivros().stream()
                .anyMatch(livro -> livro.getUsuario_model().getId_usuario().equals(idVendedor));

        if (!isVendedorDoPedido) {
            throw new RuntimeException("Você não tem permissão para recusar este pedido.");
        }

        // (Opcional) Evita que o vendedor recuse algo que já foi cancelado pelo comprador
        if ("CANCELADO".equalsIgnoreCase(pedido.getStatus_pedido())) {
            throw new RuntimeException("Este pedido já foi cancelado pelo comprador.");
        }

        // Atualiza o status e salva no banco
        pedido.setStatus_pedido("RECUSADO");
        pedidoRepository.save(pedido);
    }

    public PedidoDTO buscarPedidoPorId(Integer idPedido) {
        PedidoModel pedido = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado."));

        return mapearParaDTO(pedido);
    }

    private PedidoDTO mapearParaDTO(PedidoModel pedido) {

        // 1. Mapear os Livros (Mantém igual)
        List<LivroPedidoDTO> livrosDTO = pedido.getLivros().stream().map(livro -> {
            String urlImagem = (livro.getImagem() != null && !livro.getImagem().isEmpty())
                    ? livro.getImagem().get(0).getImagem()
                    : null;

            return new LivroPedidoDTO(
                    livro.getId_livro(),
                    livro.getTitulo(),
                    livro.getPreco(),
                    urlImagem
            );
        }).collect(Collectors.toList());

        // 2. Mapear o Endereço de Entrega (Mantém igual)
        LocalEntregaModel local = pedido.getLocalEntrega();
        EnderecoEntregaDTO enderecoDTO = null;

        if (local != null) {
            enderecoDTO = new EnderecoEntregaDTO(
                    local.getCep(),
                    local.getRua(),
                    local.getNumero(),
                    local.getBairro(),
                    local.getCidade(),
                    local.getEstado(),
                    local.getDataEntrega(),
                    local.getHoraEntrega()
            );
        }

        // ==========================================
        // NOVO: Pegar ID e Nome do Vendedor
        // ==========================================
        Integer idVendedor = null;
        String nomeVendedor = null;

        if (pedido.getLivros() != null && !pedido.getLivros().isEmpty()) {
            // Pega o modelo do usuário associado ao primeiro livro
            UsuarioModel vendedor = pedido.getLivros().get(0).getUsuario_model();
            idVendedor = vendedor.getId_usuario();
            nomeVendedor = vendedor.getNome_usuario(); // Pega o nome no UsuarioModel
        }

        // 3. Retornar o DTO principal (Atualize os parâmetros no seu DTO)
        return new PedidoDTO(
                pedido.getUsuario().getId_usuario(),
                pedido.getId_pedido(),
                pedido.getData_compra(),
                pedido.getStatus_pedido(),
                livrosDTO,
                enderecoDTO,
                idVendedor,   // Envia o ID do Vendedor pro Kotlin
                nomeVendedor  // Envia o Nome do Vendedor pro Kotlin
        );
    }
    public String confirmarEntrega(EntregaRequestDto dto) {
        // 1. Busca o pedido pelo ID
        PedidoModel pedido = pedidoRepository.findById(dto.getIdPedido())
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado."));

        // 2. Verifica se a chave informada é igual à chave salva no banco
        // Usamos equals() para comparar Strings em Java
        if (pedido.getChave_entrega() == null || !pedido.getChave_entrega().equals(dto.getChaveEntrega())) {
            throw new IllegalArgumentException("Chave de entrega inválida.");
        }

        // 3. Atualiza o status e salva
        pedido.setStatus_pedido("ENTREGUE");
        pedidoRepository.save(pedido);

        return "Entrega confirmada com sucesso!";
    }

    public void expirarPedido(Integer idPedido, Integer idUsuario) {
        // 1. Busca o pedido pelo ID
        PedidoModel pedido = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado."));

        // 2. Verifica se o usuário é o dono do pedido
        if (!pedido.getUsuario().getId_usuario().equals(idUsuario)) {
            throw new RuntimeException("Você não tem permissão para expirar este pedido.");
        }

        // 3. Atualiza o status para "EXPIRADO" e salva
        pedido.setStatus_pedido("EXPIRADO");
        pedidoRepository.save(pedido);
    }
    public Double calcularValorTotalDoPedido(Integer idPedido) {
        // Busca o pedido. Se não existir, lança uma exceção.
        PedidoModel pedido = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado com ID: " + idPedido));

        // Pega a lista de livros do pedido
        if (pedido.getLivros() == null || pedido.getLivros().isEmpty()) {
            return 0.0;
        }

        // Soma o preço de todos os livros usando Streams do Java
        return pedido.getLivros().stream()
                .mapToDouble(LivroModel::getPreco)
                .sum();
    }
    public PedidoModel atualizarStatusParaAvaliado(Integer idPedido) {
        // Busca o pedido no banco de dados
        PedidoModel pedido = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado com o ID: " + idPedido));

        // Atualiza o status
        pedido.setStatus_pedido("AVALIADO");

        // Salva a alteração no banco
        return pedidoRepository.save(pedido);
    }
    public String gerarReciboEntrega(Integer idPedido) {
        // Busca o pedido
        PedidoModel pedido = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        // Valida se existe local de entrega
        LocalEntregaModel local = pedido.getLocalEntrega();
        if (local == null) {
            throw new RuntimeException("Local de entrega não cadastrado para este pedido.");
        }

        // Formatadores para Data e Hora
        DateTimeFormatter formatadorData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatadorHora = DateTimeFormatter.ofPattern("HH:mm");

        String dataFormatada = local.getDataEntrega() != null ? local.getDataEntrega().format(formatadorData) : "Data não definida";
        String horaFormatada = local.getHoraEntrega() != null ? local.getHoraEntrega().format(formatadorHora) : "Hora não definida";
        String chave = pedido.getChave_entrega() != null ? pedido.getChave_entrega() : "Aguardando Geração";

        // Monta o texto exatamente no formato solicitado
        return String.format(
                "Pedido #%d\n" +
                        "Chave: %s\n" +
                        "Seu pagamento foi recebido !!\n" +
                        "Seu ponto de encontro é:\n" +
                        "Rua: %s,%s\n" +
                        "%s,%s\n" +
                        "CEP:%s\n" +
                        "Data/Hora de entrega\n" +
                        "%s às %s\n\n" +
                        "Atenção!!\n" +
                        "confira o livro antes de fornecer a chave de entrega.",
                pedido.getId_pedido(),
                chave,
                local.getRua(), local.getNumero(),
                local.getCidade(), local.getEstado(),
                local.getCep(),
                dataFormatada, horaFormatada
        );
    }
}