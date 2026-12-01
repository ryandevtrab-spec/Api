package com.devgroup.bookcycle.dto;

import java.time.LocalDate;

public class AvaliacaoResponseDto {
    private Integer idAvaliacao;
    private Integer idUsuarioRemetente;
    private String nomeRemetente;
    private String imagemRemetente;
    private Integer idUsuarioDestinatario;
    private Integer nota;
    private String emailRemetente;
    private String comentario;
    private LocalDate dataAvaliacao;

    // Construtores
    public AvaliacaoResponseDto() {}

    // Getters e Setters
    // (Mantenha os existentes e adicione os novos)
    public String getNomeRemetente() { return nomeRemetente; }
    public void setNomeRemetente(String nomeRemetente) { this.nomeRemetente = nomeRemetente; }

    public String getImagemRemetente() { return imagemRemetente; }
    public void setImagemRemetente(String imagemRemetente) { this.imagemRemetente = imagemRemetente; }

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

    public String getEmailRemetente() { return emailRemetente; }
    public void setEmailRemetente(String emailRemetente) { this.emailRemetente = emailRemetente; }

}