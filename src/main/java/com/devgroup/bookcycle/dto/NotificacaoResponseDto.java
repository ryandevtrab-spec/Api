package com.devgroup.bookcycle.dto;

import java.time.LocalDate;

public class NotificacaoResponseDto {

    private Integer idNotificacao;
    private RemetenteDto remetente;
    private String texto;
    private LocalDate dataEnvio;

    public NotificacaoResponseDto() {
    }

    public NotificacaoResponseDto(Integer idNotificacao, RemetenteDto remetente, String texto, LocalDate dataEnvio) {
        this.idNotificacao = idNotificacao;
        this.remetente = remetente;
        this.texto = texto;
        this.dataEnvio = dataEnvio;
    }

    // Getters e Setters
    public Integer getIdNotificacao() { return idNotificacao; }
    public void setIdNotificacao(Integer idNotificacao) { this.idNotificacao = idNotificacao; }
    public RemetenteDto getRemetente() { return remetente; }
    public void setRemetente(RemetenteDto remetente) { this.remetente = remetente; }
    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }
    public LocalDate getDataEnvio() { return dataEnvio; }
    public void setDataEnvio(LocalDate dataEnvio) { this.dataEnvio = dataEnvio; }
}