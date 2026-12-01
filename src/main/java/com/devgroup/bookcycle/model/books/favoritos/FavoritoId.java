package com.devgroup.bookcycle.model.books.favoritos;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class FavoritoId implements Serializable {

    @Column(name = "id_usuario")
    private Integer idUsuario;

    @Column(name = "id_livro")
    private Integer idLivro;

    // Construtores vazios são obrigatórios no JPA
    public FavoritoId() {}

    public FavoritoId(Integer idUsuario, Integer idLivro) {
        this.idUsuario = idUsuario;
        this.idLivro = idLivro;
    }

    // Getters e Setters

    // É OBRIGATÓRIO implementar equals() e hashCode() para chaves compostas
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FavoritoId that = (FavoritoId) o;
        return Objects.equals(idUsuario, that.idUsuario) && Objects.equals(idLivro, that.idLivro);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUsuario, idLivro);
    }
}
