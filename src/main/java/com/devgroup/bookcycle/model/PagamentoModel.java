package com.devgroup.bookcycle.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "pagamento")

public class PagamentoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pagamento")
    private Integer idPagamento;

    @Column(name = "id_pedido")
    private Integer idPedido;

    @Column(name = "valor")
    private Double valor;

    @Column(name = "data_pagamento")
    private LocalDate dataPagamento;

    @Column(name = "metodo")
    private String metodo;

    @Column(name = "parcela")
    private Integer parcela;

    public PagamentoModel() {
    }

    public PagamentoModel(Integer idPagamento, Integer idPedido, Double valor, LocalDate dataPagamento, String metodo, Integer parcela) {
        this.idPagamento = idPagamento;
        this.idPedido = idPedido;
        this.valor = valor;
        this.dataPagamento = dataPagamento;
        this.metodo = metodo;
        this.parcela = parcela;
    }

    public Integer getIdPagamento() {
        return idPagamento;
    }

    public void setIdPagamento(Integer idPagamento) {
        this.idPagamento = idPagamento;
    }

    public Integer getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Integer idPedido) {
        this.idPedido = idPedido;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(LocalDate dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public String getMetodo() {
        return metodo;
    }

    public void setMetodo(String metodo) {
        this.metodo = metodo;
    }

    public Integer getParcela() {
        return parcela;
    }

    public void setParcela(Integer parcela) {
        this.parcela = parcela;
    }
}
