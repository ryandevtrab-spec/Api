package com.devgroup.bookcycle.model.books;

import com.devgroup.bookcycle.model.books.favoritos.Favorito;
import com.devgroup.bookcycle.model.users.UsuarioModel;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "livro")
public class LivroModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_livro")
    int id_livro;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private UsuarioModel usuario_model;
    private String titulo;
    @OneToMany(mappedBy = "livro_model", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ImagensModel> imagem = new ArrayList<>();
    private String autor;
    private String tipo;
    private String genero;
    private Double preco;
    private String estado;
    @Column(columnDefinition = "TEXT")
    private String descricao;
    private String isbn;
    @CreationTimestamp // O Spring preenche com a data atual antes de salvar
    @Column(name = "data_cadastro", nullable = false, updatable = false)
    private LocalDate data_cadastro;
    @JsonIgnore
    @OneToMany(mappedBy = "livro", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Favorito> favoritadoPor = new ArrayList<>();

    public LivroModel() {
    }
    public LivroModel(int id_livro, UsuarioModel usuario_model, String titulo, List<ImagensModel> imagem, String autor, String tipo, String genero, Double preco, String estado, String descricao, String isbn, LocalDate data_cadastro, List<Favorito> favoritadoPor) {
        this.id_livro = id_livro;
        this.usuario_model = usuario_model;
        this.titulo = titulo;
        this.imagem = imagem;
        this.autor = autor;
        this.tipo = tipo;
        this.genero = genero;
        this.preco = preco;
        this.estado = estado;
        this.descricao = descricao;
        this.isbn = isbn;
        this.data_cadastro = data_cadastro;
        this.favoritadoPor = favoritadoPor;
    }

    public int getId_livro() {
        return id_livro;
    }

    public void setId_livro(int id_livro) {
        this.id_livro = id_livro;
    }

    public UsuarioModel getUsuario_model() {
        return usuario_model;
    }

    public void setUsuario_model(UsuarioModel usuario_model) {
        this.usuario_model = usuario_model;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public List<ImagensModel> getImagem() {
        return imagem;
    }

    public void setImagem(List<ImagensModel> imagem) {
        this.imagem = imagem;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public LocalDate getData_cadastro() {
        return data_cadastro;
    }

    public void setData_cadastro(LocalDate data_cadastro) {
        this.data_cadastro = data_cadastro;
    }

    public List<Favorito> getFavoritadoPor() {
        return favoritadoPor;
    }

    public void setFavoritadoPor(List<Favorito> favoritadoPor) {
        this.favoritadoPor = favoritadoPor;
    }
}
