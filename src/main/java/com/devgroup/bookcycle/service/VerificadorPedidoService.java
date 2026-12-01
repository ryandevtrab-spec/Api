package com.devgroup.bookcycle.service;
import com.devgroup.bookcycle.model.NotificacaoModel;
import com.devgroup.bookcycle.model.PedidoModel;
import com.devgroup.bookcycle.model.users.UsuarioModel;
import com.devgroup.bookcycle.repository.NotificacaoRepository;
import com.devgroup.bookcycle.repository.PedidoRepository;
import com.devgroup.bookcycle.repository.users.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class VerificadorPedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private NotificacaoRepository notificacaoRepository;

    @Autowired
    private com.devgroup.bookcycle.repository.users.UsuarioRepository usuarioRepository;

    // ID do usuário "BookCycle-Notificação" que envia as mensagens do sistema
    private static final Integer ID_USUARIO_SISTEMA = 1;

    @Scheduled(fixedRate = 60000) // Roda a cada 1 minuto
    @Transactional
    public void verificarEAtualizarPedidosExpirados() {
        LocalDate dataAtual = LocalDate.now();
        LocalTime horaAtual = LocalTime.now();

        List<PedidoModel> pedidosParaExpirar = pedidoRepository.buscarPedidosExpirados(dataAtual, horaAtual);

        if (!pedidosParaExpirar.isEmpty()) {

            // Busca o remetente padrão (Sistema)
            UsuarioModel sistemaRemetente = usuarioRepository.findById(ID_USUARIO_SISTEMA)
                    .orElseThrow(() -> new RuntimeException("Usuário de notificação do sistema não encontrado!"));

            List<NotificacaoModel> novasNotificacoes = new ArrayList<>();

            for (PedidoModel pedido : pedidosParaExpirar) {
                // 1. Atualiza o status
                pedido.setStatus_pedido("EXPIRADO");

                // Texto padrão da notificação
                String texto = "Pedido #" + pedido.getId_pedido() + "\nEste pedido foi EXPIRADO pois passou da data e hora de entrega combinadas no ponto de encontro.";

                // 2. Cria a notificação para o Cliente (Comprador)
                NotificacaoModel notifCliente = new NotificacaoModel();
                notifCliente.setRemetente(sistemaRemetente);
                notifCliente.setDestinatario(pedido.getUsuario()); // O dono do pedido é o comprador
                notifCliente.setTexto(texto);
                notifCliente.setDataEnvio(LocalDate.now());
                novasNotificacoes.add(notifCliente);

                // 3. Cria a notificação para o Vendedor
                // Assumindo que LivroModel tem uma relação com UsuarioModel (o dono do livro/vendedor)
                if (pedido.getLivros() != null && !pedido.getLivros().isEmpty()) {
                    // Pega o dono do primeiro livro (vendedor)
                    UsuarioModel vendedor = pedido.getLivros().get(0).getUsuario_model();

                    NotificacaoModel notifVendedor = new NotificacaoModel();
                    notifVendedor.setRemetente(sistemaRemetente);
                    notifVendedor.setDestinatario(vendedor);
                    notifVendedor.setTexto(texto);
                    notifVendedor.setDataEnvio(LocalDate.now());
                    novasNotificacoes.add(notifVendedor);
                }
            }

            // Salva as alterações nos pedidos
            pedidoRepository.saveAll(pedidosParaExpirar);

            // Salva todas as notificações no banco de uma vez só
            notificacaoRepository.saveAll(novasNotificacoes);

            System.out.println(pedidosParaExpirar.size() + " pedido(s) expirado(s) e notificações enviadas.");
        }
    }
}