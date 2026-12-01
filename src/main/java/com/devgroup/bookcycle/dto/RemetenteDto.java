package com.devgroup.bookcycle.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RemetenteDto {

    @JsonProperty("id_usuario")
    private Integer idUsuario;

    @JsonProperty("nome_usuario")
    private String nomeUsuario;

    @JsonProperty("imagem_perfil")
    private String imagemPerfil;

    @JsonProperty("email")
    private String email;

    public RemetenteDto() {
    }

    public RemetenteDto(Integer idUsuario, String nomeUsuario, String imagemPerfil, String email) {
        this.idUsuario = idUsuario;
        this.nomeUsuario = nomeUsuario;
        this.imagemPerfil = imagemPerfil;
        this.email = email;
    }

    // Getters e Setters
    public Integer getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }
    public String getNomeUsuario() { return nomeUsuario; }
    public void setNomeUsuario(String nomeUsuario) { this.nomeUsuario = nomeUsuario; }
    public String getImagemPerfil() { return imagemPerfil; }
    public void setImagemPerfil(String imagemPerfil) { this.imagemPerfil = imagemPerfil; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}