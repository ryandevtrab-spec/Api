package com.devgroup.bookcycle.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "avaliacao")
public class AvaliacaoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_avaliacao")
    private Integer idAvaliacao;

    @Column(name = "id_usuario_remetente", nullable = false)
    private Integer idUsuarioRemetente;

    @Column(name = "id_usuario_destinatario", nullable = false)
    private Integer idUsuarioDestinatario;

    @Column(name = "nota", nullable = false)
    private Integer nota;

    @Column(name = "comentario", columnDefinition = "TEXT")
    private String comentario;

    @Column(name = "data_avaliacao", nullable = false)
    private LocalDate dataAvaliacao;

    // Construtores
    public AvaliacaoModel() {}

    // Getters e Setters
    public Integer getIdAvaliacao() { return idAvaliacao; }
    public void setIdAvaliacao(Integer idAvaliacao) { this.idAvaliacao = idAvaliacao; }

    public Integer getIdUsuarioRemetente() { return idUsuarioRemetente; }
    public void setIdUsuarioRemetente(Integer idUsuarioRemetente) { this.idUsuarioRemetente = idUsuarioRemetente; }

    public Integer getIdUsuarioDestinatario() { return idUsuarioDestinatario; }
    public void setIdUsuarioDestinatario(Integer idUsuarioDestinatario) { this.idUsuarioDestinatario = idUsuarioDestinatario; }

    public Integer getNota() { return nota; }
    public void setNota(Integer nota) { this.nota = nota; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public LocalDate getDataAvaliacao() { return dataAvaliacao; }
    public void setDataAvaliacao(LocalDate dataAvaliacao) { this.dataAvaliacao = dataAvaliacao; }
}