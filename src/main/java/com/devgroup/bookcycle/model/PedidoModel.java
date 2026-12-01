package com.devgroup.bookcycle.model;

import com.devgroup.bookcycle.model.books.LivroModel;
import com.devgroup.bookcycle.model.users.UsuarioModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "pedido")
public class PedidoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido")
    private Integer id_pedido;

    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private UsuarioModel usuario;

    @Column(name = "data_compra", nullable = false)
    private LocalDate data_compra;

    @Column(name = "status_pedido", nullable = false, length = 50)
    private String status_pedido;

    @Column(name = "chave_entrega", length = 100)
    private String chave_entrega;

    @ManyToMany
    @JoinTable(
            name = "possui",
            joinColumns = @JoinColumn(name = "id_pedido"),
            inverseJoinColumns = @JoinColumn(name = "id_livro")
    )
    @JsonIgnore
    private List<LivroModel> livros;

    // NOVO: Relacionamento bidirecional com o Local de Entrega
    @OneToOne(mappedBy = "pedido", cascade = CascadeType.ALL)
    private LocalEntregaModel localEntrega;

    @OneToOne
    @JoinColumn(name = "id_pagamento")
    private PagamentoModel pagamento;


    public Integer getId_pedido() {
        return id_pedido;
    }

    public void setId_pedido(Integer id_pedido) {
        this.id_pedido = id_pedido;
    }

    public UsuarioModel getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioModel usuario) {
        this.usuario = usuario;
    }

    public LocalDate getData_compra() {
        return data_compra;
    }

    public void setData_compra(LocalDate data_compra) {
        this.data_compra = data_compra;
    }

    public String getStatus_pedido() {
        return status_pedido;
    }

    public void setStatus_pedido(String status_pedido) {
        this.status_pedido = status_pedido;
    }

    public String getChave_entrega() {
        return chave_entrega;
    }

    public void setChave_entrega(String chave_entrega) {
        this.chave_entrega = chave_entrega;
    }

    public List<LivroModel> getLivros() {
        return livros;
    }

    public void setLivros(List<LivroModel> livros) {
        this.livros = livros;
    }

    public LocalEntregaModel getLocalEntrega() {
        return localEntrega;
    }

    public void setLocalEntrega(LocalEntregaModel localEntrega) {
        this.localEntrega = localEntrega;
    }

    public PagamentoModel getPagamento() {
        return pagamento;
    }

    public void setPagamento(PagamentoModel pagamento) {
        this.pagamento = pagamento;
    }
}