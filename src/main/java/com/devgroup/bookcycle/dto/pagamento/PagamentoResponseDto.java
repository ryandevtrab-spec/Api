package com.devgroup.bookcycle.dto.pagamento;

public class PagamentoResponseDto {
    private Integer idPedido;
    private Double valor;
    private String metodo;
    private Integer parcela;
    private String chave_entrega;

    public PagamentoResponseDto() {}

    public PagamentoResponseDto(Integer idPedido, Double valor, String metodo, Integer parcela, String chave_entrega) {
        this.idPedido = idPedido;
        this.valor = valor;
        this.metodo = metodo;
        this.parcela = parcela;
        this.chave_entrega = chave_entrega;
    }

    // Getters e Setters
    public Integer getIdPedido() { return idPedido; }
    public void setIdPedido(Integer idPedido) { this.idPedido = idPedido; }

    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }

    public String getMetodo() { return metodo; }
    public void setMetodo(String metodo) { this.metodo = metodo; }

    public Integer getParcela() { return parcela; }
    public void setParcela(Integer parcela) { this.parcela = parcela; }

    public String getChave_entrega() { return chave_entrega; }
    public void setChave_entrega(String chave_entrega) { this.chave_entrega = chave_entrega; }
}