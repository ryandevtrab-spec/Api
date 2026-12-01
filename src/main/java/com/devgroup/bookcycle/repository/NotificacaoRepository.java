package com.devgroup.bookcycle.repository;

import com.devgroup.bookcycle.model.NotificacaoModel;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificacaoRepository extends org.springframework.data.jpa.repository.JpaRepository<NotificacaoModel, Integer> {

    @Query("SELECT n FROM NotificacaoModel n WHERE n.destinatario.id_usuario = :idUsuario ORDER BY n.dataEnvio DESC, n.idNotificacao DESC")
    List<NotificacaoModel> buscarPorIdDestinatario(@Param("idUsuario") Integer idUsuario);
}
