package com.devgroup.bookcycle.controller;

import com.devgroup.bookcycle.dto.AvaliacaoRequestDto;
import com.devgroup.bookcycle.dto.AvaliacaoResponseDto;
import com.devgroup.bookcycle.dto.pagamento.PagamentoRequestDto;
import com.devgroup.bookcycle.dto.pagamento.PagamentoResponseDto;
import com.devgroup.bookcycle.service.PagamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pagamentos")
@CrossOrigin("*")
public class PagamentoController {

    @Autowired
    private PagamentoService pagamentoService;

    @PostMapping("/processar")
    public ResponseEntity<?> realizarPagamento(@RequestBody PagamentoRequestDto dto) {
        try {
            PagamentoResponseDto response = pagamentoService.processarPagamento(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro interno ao processar pagamento.");
        }
    }
    @PostMapping("avaliar/enviar")
    public ResponseEntity<?> registrarAvaliacao(@RequestBody AvaliacaoRequestDto dto) {
        try {
            AvaliacaoResponseDto response = pagamentoService.criarAvaliacao(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro ao registrar avaliação.");
        }
    }
    @GetMapping("/avaliar/usuario/{id}")
    public ResponseEntity<List<AvaliacaoResponseDto>> buscarAvaliacoesPorUsuario(@PathVariable Integer id) {
        try {
            List<AvaliacaoResponseDto> avaliacoes = pagamentoService.buscarAvaliacoesPorUsuario(id);

            if (avaliacoes.isEmpty()) {
                return ResponseEntity.ok(avaliacoes);
            }

            return ResponseEntity.ok(avaliacoes); // Retorna 200 com a lista
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}