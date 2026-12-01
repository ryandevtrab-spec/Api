package com.devgroup.bookcycle.dto.pedido;

import java.time.LocalDate;

public record PedidoResponseDTO(
        Integer idPedido,
        LocalDate dataCompra,
        String statusPedido
) {}