package com.devgroup.bookcycle.dto.usuarioDTO.usuarioResponse;

public class UsuarioResponseDTO {
    private Integer id_usuario;
    private String nome_usuario;
    private String imagem_perfil;
    private String email;

    public UsuarioResponseDTO(Integer id_usuario,String nome_usuario, String imagem_perfil, String email) {
        this.id_usuario = id_usuario;
        this.nome_usuario = nome_usuario;
        this.imagem_perfil = imagem_perfil;
        this.email = email;
    }
    public UsuarioResponseDTO() {}
    public Integer getId_usuario() {return id_usuario;}
    public void setId_usuario(Integer id_usuario) {this.id_usuario = id_usuario;}
    public String getImagem_perfil() {return imagem_perfil;}
    public void setImagem_perfil(String imagem_perfil) {this.imagem_perfil = imagem_perfil;}
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getNome_usuario() {return nome_usuario;}
    public void setNome_usuario(String nome_usuario) {this.nome_usuario = nome_usuario;}
}
