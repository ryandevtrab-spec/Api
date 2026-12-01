package com.devgroup.bookcycle.controller;

import com.devgroup.bookcycle.dto.NotificacaoRequestDto;
import com.devgroup.bookcycle.dto.NotificacaoResponseDto;
import com.devgroup.bookcycle.dto.RemetenteDto;
import com.devgroup.bookcycle.model.NotificacaoModel;
import com.devgroup.bookcycle.repository.NotificacaoRepository;
import com.devgroup.bookcycle.service.SuporteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/suporte")
@CrossOrigin("*")
public class SuporteController {
    @Autowired
    private SuporteService  suporteService;

    @PostMapping("/notificacao/enviar")
    public ResponseEntity<NotificacaoModel> enviarNotificacao(@RequestBody NotificacaoRequestDto request) {
        try {
            NotificacaoModel notificacaoSalva = suporteService.enviarNotificacao(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(notificacaoSalva);
        } catch (RuntimeException e) {
            // Caso o usuário não seja encontrado, retorna um erro 404 ou 400
            return ResponseEntity.badRequest().build();
        }
    }
    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<NotificacaoResponseDto>> buscarNotificacoesDoUsuario(@PathVariable Integer idUsuario) {

        List<NotificacaoResponseDto> responseDtos = suporteService.obterNotificacoesPorUsuario(idUsuario);

        if (responseDtos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(responseDtos);
    }


}
