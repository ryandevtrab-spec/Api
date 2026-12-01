package com.devgroup.bookcycle.dto.livroDTO.brasilApi;

public class LivroResponse {

    private String titulo;
    private String autor;
    private String isbn;
    private String descricao;
    private String sinopse;
    private String editora;
    private Integer ano;
    private String generos;


    public LivroResponse() {
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    // Getters e Setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getGeneros() { return generos; }
    public void setGeneros(String generos) { this.generos = generos; }
}