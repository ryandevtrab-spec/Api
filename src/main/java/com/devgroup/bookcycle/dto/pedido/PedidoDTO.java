package com.devgroup.bookcycle.dto.pedido;

import java.time.LocalDate;
import java.util.List;

public record PedidoDTO(
        Integer idCliente,
        Integer idPedido,
        LocalDate dataCompra,
        String statusPedido,
        List<LivroPedidoDTO> livros,
        EnderecoEntregaDTO endereco,
        Integer idVendedor,
        String nomeVendedor

) {}
