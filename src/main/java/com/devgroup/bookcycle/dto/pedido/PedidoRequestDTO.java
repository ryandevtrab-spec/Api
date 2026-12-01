package com.devgroup.bookcycle.dto.pedido;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public record PedidoRequestDTO(
        Integer idUsuario,
        List<Integer> idLivros,
        // Campo chaveEntrega removido daqui
        String cep,
        String rua,
        String numero,
        String bairro,
        String cidade,
        String estado,
        LocalDate dataEntrega,
        LocalTime horaEntrega
) {}