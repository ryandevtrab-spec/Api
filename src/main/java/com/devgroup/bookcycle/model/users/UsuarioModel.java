package com.devgroup.bookcycle.model.users;

import com.devgroup.bookcycle.model.books.LivroModel;
import com.devgroup.bookcycle.model.books.favoritos.Favorito;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "usuario")
@Inheritance(strategy = InheritanceType.JOINED)

public class UsuarioModel {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer id_usuario;

    private String nome_usuario;
    private String email;
    @Column(length = 255, nullable = false)
    private String senha;
    @Column(name = "imagem_perfil", length = 255)
    private String imagem_perfil;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate data_cadastro;
    private String telefone;
    private String rua;
    private String cep;
    private String numero;
    private String bairro;
    private String cidade;
    private String estado;
    @JsonIgnore
    @OneToMany(mappedBy = "usuario_model", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LivroModel> livros = new ArrayList<>();
    @JsonIgnore
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Favorito> livrosFavoritos = new ArrayList<>();

    public UsuarioModel() {
    }

    public UsuarioModel(Integer id_usuario, String nome_usuario, String email, String senha, String imagem_perfil, LocalDate data_cadastro, String telefone, String rua, String cep, String numero, String bairro, String cidade, String estado) {
        this.id_usuario = id_usuario;
        this.nome_usuario = nome_usuario;
        this.email = email;
        this.senha = senha;
        this.imagem_perfil = imagem_perfil;
        this.data_cadastro = data_cadastro;
        this.telefone = telefone;
        this.rua = rua;
        this.cep = cep;
        this.numero = numero;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
    }
    public Integer getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(Integer id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getNome_usuario() {
        return nome_usuario;
    }

    public void setNome_usuario(String nome_usuario) {
        this.nome_usuario = nome_usuario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getImagem_perfil() {
        return imagem_perfil;
    }

    public void setImagem_perfil(String imagem_perfil) {
        this.imagem_perfil = imagem_perfil;
    }

    public LocalDate getData_cadastro() {
        return data_cadastro;
    }

    public void setData_cadastro(LocalDate data_cadastro) {
        this.data_cadastro = data_cadastro;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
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

    public List<LivroModel> getLivros() {
        return livros;
    }

    public void setLivros(List<LivroModel> livros) {
        this.livros = livros;
    }

    public List<Favorito> getLivrosFavoritos() {
        return livrosFavoritos;
    }

    public void setLivrosFavoritos(List<Favorito> livrosFavoritos) {
        this.livrosFavoritos = livrosFavoritos;
    }
}
