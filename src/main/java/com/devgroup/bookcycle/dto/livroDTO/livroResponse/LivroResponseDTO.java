package com.devgroup.bookcycle.dto.livroDTO.livroResponse;

public class LivroResponseDTO {
    String titulo;
    String autor;
    String sinopse;
    String editoraDataPublish;


    public LivroResponseDTO(String titulo, String autor, String sinopse, String editoraDataPublish) {
        this.titulo = titulo;
        this.autor = autor;
        this.sinopse = sinopse;
        this.editoraDataPublish = editoraDataPublish;
    }

    public LivroResponseDTO() {
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public String getEditoraDataPublish() {
        return editoraDataPublish;
    }

    public void setEditoraDataPublish(String editoraDataPublish) {
        this.editoraDataPublish = editoraDataPublish;
    }
}
