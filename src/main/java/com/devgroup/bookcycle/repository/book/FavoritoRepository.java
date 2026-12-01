package com.devgroup.bookcycle.repository.book;

import com.devgroup.bookcycle.model.books.favoritos.Favorito;
import com.devgroup.bookcycle.model.books.favoritos.FavoritoId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FavoritoRepository extends JpaRepository<Favorito, FavoritoId> {
    @Query("SELECT f FROM Favorito f WHERE f.usuario.id_usuario = :id")
    List<Favorito> findByUsuarioId_usuario(@Param("id") Integer idUsuario);
}
