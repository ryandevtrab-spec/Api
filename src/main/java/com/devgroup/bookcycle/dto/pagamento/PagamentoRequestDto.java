package com.devgroup.bookcycle.dto.pagamento;

public class PagamentoRequestDto {
    private Integer idPedido;
    private Double valor;
    private String metodo;
    private Integer parcela;

    // Getters e Setters
    public Integer getIdPedido() { return idPedido; }
    public void setIdPedido(Integer idPedido) { this.idPedido = idPedido; }

    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }

    public String getMetodo() { return metodo; }
    public void setMetodo(String metodo) { this.metodo = metodo; }

    public Integer getParcela() { return parcela; }
    public void setParcela(Integer parcela) { this.parcela = parcela; }
}