package com.devgroup.bookcycle.dto;

public class NotificacaoRequestDto {
    private Integer idRemetente;
    private Integer idDestinatario;
    private String texto;

    // Getters e Setters
    public Integer getIdRemetente() { return idRemetente; }
    public void setIdRemetente(Integer idRemetente) { this.idRemetente = idRemetente; }
    public Integer getIdDestinatario() { return idDestinatario; }
    public void setIdDestinatario(Integer idDestinatario) { this.idDestinatario = idDestinatario; }
    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }
}