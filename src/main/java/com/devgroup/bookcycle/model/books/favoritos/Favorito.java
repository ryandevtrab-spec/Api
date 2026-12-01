package com.devgroup.bookcycle.model.books.favoritos;

import com.devgroup.bookcycle.model.books.LivroModel;
import com.devgroup.bookcycle.model.users.UsuarioModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.springframework.data.domain.Persistable;

@Entity
@Table(name = "favorito")
public class Favorito implements Persistable<FavoritoId> {

    @EmbeddedId
    private FavoritoId id = new FavoritoId();

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY) // ADICIONADO LAZY AQUI
    @MapsId("idUsuario")
    @JoinColumn(name = "id_usuario")
    private UsuarioModel usuario;

    @ManyToOne(fetch = FetchType.LAZY) // ADICIONADO LAZY AQUI
    @MapsId("idLivro")
    @JoinColumn(name = "id_livro")
    private LivroModel livro;

    // ADICIONADO CONTROLE DE NOVO REGISTRO
    @Transient
    private boolean isNew = true;

    public Favorito(FavoritoId id, UsuarioModel usuario, LivroModel livro) {
        this.id = id;
        this.usuario = usuario;
        this.livro = livro;
    }

    public Favorito() {
    }

    @Override
    public FavoritoId getId() {
        return id;
    }

    // CORRIGIDO PARA RETORNAR A VARIÁVEL
    @Override
    public boolean isNew() {
        return isNew;
    }

    // MARCA COMO 'FALSO' APÓS SALVAR OU CARREGAR DO BANCO
    @PostPersist
    @PostLoad
    void markNotNew() {
        this.isNew = false;
    }

    public void setId(FavoritoId id) {
        this.id = id;
    }

    public UsuarioModel getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioModel usuario) {
        this.usuario = usuario;
    }

    public LivroModel getLivro() {
        return livro;
    }

    public void setLivro(LivroModel livro) {
        this.livro = livro;
    }
}