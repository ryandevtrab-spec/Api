package com.devgroup.bookcycle.dto.pedido;

import java.time.LocalDate;
import java.time.LocalTime;

public record EnderecoEntregaDTO(
        String cep,
        String rua,
        String numero,
        String bairro,
        String cidade,
        String estado,
        LocalDate dataEntrega,
        LocalTime horaEntrega
) {}
