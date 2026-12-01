package com.devgroup.bookcycle.model.books;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "imagem")
public class ImagensModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_imagem")
    int id_imagem;
    @JsonIgnore
    @JoinColumn(name = "id_livro", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private LivroModel livro_model;
    @Column(name = "imagem")
    private String imagem;

    public ImagensModel() {
    }
    public ImagensModel(LivroModel livro_model, String imagem) {
        this.livro_model = livro_model;
        this.imagem = imagem;
    }
    public int getId_imagem() {
        return id_imagem;
    }
    public void setId_imagem(int id_imagem) {
        this.id_imagem = id_imagem;
    }
    public LivroModel getLivro_model() {
        return livro_model;
    }
    public void setLivro_model(LivroModel livro_model) {
        this.livro_model = livro_model;
    }
    public String getImagem() {
        return imagem;
    }
    public void setImagem(String imagem) {
        this.imagem = imagem;
    }


}
