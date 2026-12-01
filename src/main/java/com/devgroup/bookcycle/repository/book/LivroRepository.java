package com.devgroup.bookcycle.repository.book;

import com.devgroup.bookcycle.model.books.LivroModel;
import com.devgroup.bookcycle.model.books.favoritos.Favorito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LivroRepository extends JpaRepository<LivroModel, Integer> {
    @Query("""
        SELECT DISTINCT l
        FROM LivroModel l
        JOIN FETCH l.usuario_model
        LEFT JOIN FETCH l.imagem
        WHERE l NOT IN (
            SELECT livro
            FROM PedidoModel p
            JOIN p.livros livro
            WHERE p.status_pedido IN ('PAGAMENTO PENDENTE', 'ENTREGUE', 'PAGO', 'AVALIADO')
        )
    """)
    List<LivroModel> findAllComImagens();
    //------------------------------------------------------------------------------------------------------------------
    @Query("""
    SELECT l
    FROM LivroModel l
    WHERE LOWER(l.genero) LIKE LOWER(CONCAT('%', :genero, '%')) and l not in(
    
        SELECT livro
        FROM PedidoModel p
        JOIN p.livros livro
        WHERE p.status_pedido IN ('PAGAMENTO PENDENTE', 'ENTREGUE', 'PAGO', 'AVALIADO')
    )
""")
    List<LivroModel> findByGenero(String genero);
    //------------------------------------------------------------------------------------------------------------------
    @Query("""
    SELECT l
    FROM LivroModel l
    WHERE LOWER(l.titulo) LIKE LOWER(CONCAT('%', :titulo, '%'))and l not in(
    
        SELECT livro
        FROM PedidoModel p
        JOIN p.livros livro
        WHERE p.status_pedido IN ('PAGAMENTO PENDENTE', 'ENTREGUE', 'PAGO', 'AVALIADO')
    )
""")
    List<LivroModel> findByTitulo(String titulo);
    //------------------------------------------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------------------------------------
    @Query("SELECT l FROM LivroModel l WHERE l.usuario_model.id_usuario = :id_usuario")
    List<LivroModel> findByIdUsuario(@Param("id_usuario") Integer id_usuario);
    //------------------------------------------------------------------------------------------------------------------
    @Query("""
        SELECT DISTINCT l
        FROM LivroModel l
        WHERE l.usuario_model.id_usuario = :id_usuario
        AND l NOT IN (
            SELECT livro
            FROM PedidoModel p
            JOIN p.livros livro
            WHERE p.status_pedido IN ('AVALIADO', 'PAGO', 'ENTREGUE')
        )
    """)
    List<LivroModel> findLivrosDisponiveisByUsuarioId(@Param("id_usuario") Integer id_usuario);
}
