package com.devgroup.bookcycle.dto.pedido;

public record LivroPedidoDTO(
        int idLivro,
        String titulo,
        Double preco,
        String imagem
) {}
