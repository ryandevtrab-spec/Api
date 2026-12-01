package com.devgroup.bookcycle.service;

import com.devgroup.bookcycle.dto.NotificacaoRequestDto;
import com.devgroup.bookcycle.dto.NotificacaoResponseDto;
import com.devgroup.bookcycle.dto.RemetenteDto;
import com.devgroup.bookcycle.model.NotificacaoModel;
import com.devgroup.bookcycle.model.users.UsuarioModel;
import com.devgroup.bookcycle.repository.NotificacaoRepository;
import com.devgroup.bookcycle.repository.users.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SuporteService {

    @Autowired
    private NotificacaoRepository notificacaoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public NotificacaoModel enviarNotificacao(NotificacaoRequestDto request) {
        // Busca os usuários no banco de dados
        UsuarioModel remetente = usuarioRepository.findById(request.getIdRemetente())
                .orElseThrow(() -> new RuntimeException("Remetente não encontrado com ID: " + request.getIdRemetente()));

        UsuarioModel destinatario = usuarioRepository.findById(request.getIdDestinatario())
                .orElseThrow(() -> new RuntimeException("Destinatário não encontrado com ID: " + request.getIdDestinatario()));

        // Cria a notificação
        NotificacaoModel novaNotificacao = new NotificacaoModel();
        novaNotificacao.setRemetente(remetente);
        novaNotificacao.setDestinatario(destinatario);
        novaNotificacao.setTexto(request.getTexto());

        // A data de envio é gerada automaticamente pelo Hibernate devido ao @CreationTimestamp na model

        // Salva e retorna
        return notificacaoRepository.save(novaNotificacao);
    }
    public List<NotificacaoResponseDto> obterNotificacoesPorUsuario(Integer idUsuario) {
        List<NotificacaoModel> notificacoes = notificacaoRepository.buscarPorIdDestinatario(idUsuario);

        // Converte a lista de Model para a lista de DTO
        return notificacoes.stream().map(notificacao -> {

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
                    notificacao.getDataEnvio()
            );

        }).toList();
    }
}
