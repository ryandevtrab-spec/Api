package com.devgroup.bookcycle.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "local_entrega")
public class LocalEntregaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_local_entrega")
    private Integer idLocalEntrega;

    // Relacionamento OneToOne com Pedido
    @JsonIgnore
    @OneToOne
    @JoinColumn(name = "id_pedido", nullable = false)
    private PedidoModel pedido;

    @Column(nullable = false, length = 20)
    private String cep;

    @Column(nullable = false, length = 150)
    private String rua;

    @Column(nullable = false, length = 20)
    private String numero;

    // O nome da coluna no banco está como 'bairo' (sem os dois 'r'),
    // mas no Java podemos usar a grafia correta
    @Column(name = "bairo", nullable = false, length = 100)
    private String bairro;

    @Column(nullable = false, length = 100)
    private String cidade;

    @Column(nullable = false, length = 50)
    private String estado;

    @Column(name = "data_entrega")
    private LocalDate dataEntrega;

    @Column(name = "hora_entrega")
    private LocalTime horaEntrega;

    // Construtores, Getters e Setters...

    public LocalEntregaModel() {
    }
    public LocalEntregaModel(Integer idLocalEntrega) {
        this.idLocalEntrega = idLocalEntrega;
        this.dataEntrega = LocalDate.now();
        this.horaEntrega = LocalTime.now();
        this.cep = cep;
        this.rua = rua;
        this.numero = numero;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
    }

    public Integer getIdLocalEntrega() {
        return idLocalEntrega;
    }

    public void setIdLocalEntrega(Integer idLocalEntrega) {
        this.idLocalEntrega = idLocalEntrega;
    }

    public PedidoModel getPedido() {
        return pedido;
    }

    public void setPedido(PedidoModel pedido) {
        this.pedido = pedido;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(LocalDate dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public LocalTime getHoraEntrega() {
        return horaEntrega;
    }

    public void setHoraEntrega(LocalTime horaEntrega) {
        this.horaEntrega = horaEntrega;
    }
}