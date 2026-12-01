package com.devgroup.bookcycle.controller;

import com.devgroup.bookcycle.dto.*;
import com.devgroup.bookcycle.model.ChamadoModel;
import com.devgroup.bookcycle.service.ChamadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chamado")
@CrossOrigin("*")
public class ChamadoController {

    @Autowired
    private ChamadoService chamadoService;

    @PostMapping(value = "/criarChamado", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ChamadoResponseDTO> criarChamado(@ModelAttribute ChamadoRequestDTO dto) {
        ChamadoResponseDTO response = chamadoService.criarChamado(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/listarTodos")
    public ResponseEntity<List<ChamadoResponseDTO>> listarTodos() {
        List<ChamadoResponseDTO> chamados = chamadoService.buscarTodosOsChamados();

        if (chamados.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(chamados);
    }
    @PutMapping("/{idChamado}/atender")
    public ResponseEntity<Void> atenderChamado(
            @PathVariable Integer idChamado,
            @RequestParam Integer idSuporte) {

        chamadoService.atenderChamado(idChamado, idSuporte);
        return ResponseEntity.ok().build();
    }
    @PostMapping("/{idChamado}/resolver")
    public ResponseEntity<NotificacaoResponseDto> resolverENotificar(
            @PathVariable Integer idChamado,
            @RequestBody ResolucaoChamadoDTO dto) {

        // Agora o service retorna exatamente o DTO formatado
        NotificacaoResponseDto response = chamadoService.resolverChamado(idChamado, dto);

        return ResponseEntity.ok(response);
    }
    @GetMapping("/{idChamado}/detalhes")
    public ResponseEntity<ChamadoDetalhesResponseDTO> buscarDetalhes(@PathVariable Integer idChamado) {
        ChamadoDetalhesResponseDTO detalhes = chamadoService.buscarDetalhesChamado(idChamado);
        return ResponseEntity.ok(detalhes);
    }
}