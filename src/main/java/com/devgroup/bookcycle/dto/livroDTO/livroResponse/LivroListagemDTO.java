package com.devgroup.bookcycle.dto.livroDTO.livroResponse;

import java.util.List;

public class LivroListagemDTO {
    private Integer id_livro;
    private Integer id_vendedor;
    private String nome_vendedor;
    private String imagem_perfil_vendedor;
    private String email_vendedor;
    private String titulo;
    private Double preco;
    private String genero;
    private String descricao;
    private String autor;
    private String tipo;
    private List<String> imagem;


    public LivroListagemDTO(Integer id_livro, Integer id_vendedor, String nome_vendedor, String imagem_perfil_vendedor, String email_vendedor, String titulo, Double preco, String genero, String descricao, String autor, String tipo, List<String> imagem) {
        this.id_livro = id_livro;
        this.id_vendedor = id_vendedor;
        this.nome_vendedor = nome_vendedor;
        this.imagem_perfil_vendedor = imagem_perfil_vendedor;
        this.email_vendedor = email_vendedor;
        this.titulo = titulo;
        this.preco = preco;
        this.genero = genero;
        this.descricao = descricao;
        this.autor = autor;
        this.tipo = tipo;
        this.imagem = imagem;
    }


    // Getters e Setters
    public Integer getId_livro() { return id_livro; }
    public void setId_livro(Integer id_livro) { this.id_livro = id_livro; }

    public Integer getId_vendedor() { return id_vendedor; }
    public void setId_vendedor(Integer id_vendedor) { this.id_vendedor = id_vendedor; }

    public String getNome_vendedor() { return nome_vendedor; }
    public void setNome_vendedor(String nome_vendedor) { this.nome_vendedor = nome_vendedor; }

    public String getImagem_perfil_vendedor() { return imagem_perfil_vendedor; }
    public void setImagem_perfil_vendedor(String imagem_perfil_vendedor) { this.imagem_perfil_vendedor = imagem_perfil_vendedor; }

    public String getEmail_vendedor() { return email_vendedor; }
    public void setEmail_vendedor(String email_vendedor) { this.email_vendedor = email_vendedor; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public Double getPreco() { return preco; }
    public void setPreco(Double preco) { this.preco = preco; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public List<String> getImagem() { return imagem; }
    public void setImagem(List<String> imagem) { this.imagem = imagem; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
}