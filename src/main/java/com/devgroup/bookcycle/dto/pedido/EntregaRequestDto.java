package com.devgroup.bookcycle.dto.pedido;

public class EntregaRequestDto {
    private Integer idPedido;
    private String chaveEntrega;

    // Getters e Setters
    public Integer getIdPedido() { return idPedido; }
    public void setIdPedido(Integer idPedido) { this.idPedido = idPedido; }

    public String getChaveEntrega() { return chaveEntrega; }
    public void setChaveEntrega(String chaveEntrega) { this.chaveEntrega = chaveEntrega; }
}
