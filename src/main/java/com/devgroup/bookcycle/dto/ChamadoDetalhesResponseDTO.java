package com.devgroup.bookcycle.dto;

import java.time.LocalDate;
import java.util.List;

public record ChamadoDetalhesResponseDTO(
        UsuarioResumoDTO cliente,
        UsuarioResumoDTO vendedor,
        List<LivroResumoDTO> livros,
        String statusPedido,
        LocalDate dataCompra,
        String formaPagamento,
        Integer totalParcelas,
        Double valorTotal
) {}
