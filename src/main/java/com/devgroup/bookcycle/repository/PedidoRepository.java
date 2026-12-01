package com.devgroup.bookcycle.repository;

import com.devgroup.bookcycle.model.PedidoModel;
import feign.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<PedidoModel, Integer> {
    //---------------------------------------------------------------------------
    //---------------------------------------------------------------------------
    @Query("SELECT p FROM PedidoModel p WHERE p.usuario.id_usuario = :idUsuario order by p.data_compra desc")
    List<PedidoModel> findByUsuarioId(Integer idUsuario);
    //---------------------------------------------------------------------------
    //---------------------------------------------------------------------------
    @Query("SELECT DISTINCT p FROM PedidoModel p " +
            "JOIN p.livros l WHERE l.usuario_model.id_usuario = :idDonoDoLivro AND p.status_pedido " +
            "NOT IN ('RECUSADO', 'CANCELADO') order by p.data_compra desc")
    List<PedidoModel> findPedidosContendoMeusLivros(@Param("idDonoDoLivro") Integer idDonoDoLivro);
    //---------------------------------------------------------------------------
    //---------------------------------------------------------------------------
    @Query("SELECT p FROM PedidoModel p " +
            "WHERE p.status_pedido NOT IN ('EXPIRADO', 'ENTREGUE', 'CANCELADO') " +
            "AND p.localEntrega IS NOT NULL " +
            "AND (p.localEntrega.dataEntrega < :dataAtual " +
            "OR (p.localEntrega.dataEntrega = :dataAtual AND p.localEntrega.horaEntrega < :horaAtual))")
    List<PedidoModel> buscarPedidosExpirados(@Param("dataAtual") LocalDate dataAtual,
                                             @Param("horaAtual") LocalTime horaAtual);

}
