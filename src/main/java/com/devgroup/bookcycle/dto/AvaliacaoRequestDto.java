package com.devgroup.bookcycle.dto;

public class AvaliacaoRequestDto {
    private Integer idUsuarioRemetente;
    private Integer idUsuarioDestinatario;
    private Integer nota;
    private String comentario;

    // Getters e Setters
    public Integer getIdUsuarioRemetente() { return idUsuarioRemetente; }
    public void setIdUsuarioRemetente(Integer idUsuarioRemetente) { this.idUsuarioRemetente = idUsuarioRemetente; }

    public Integer getIdUsuarioDestinatario() { return idUsuarioDestinatario; }
    public void setIdUsuarioDestinatario(Integer idUsuarioDestinatario) { this.idUsuarioDestinatario = idUsuarioDestinatario; }

    public Integer getNota() { return nota; }
    public void setNota(Integer nota) { this.nota = nota; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }
}