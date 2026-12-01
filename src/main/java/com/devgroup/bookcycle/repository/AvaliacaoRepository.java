package com.devgroup.bookcycle.repository;

import com.devgroup.bookcycle.model.AvaliacaoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AvaliacaoRepository extends JpaRepository<AvaliacaoModel, Integer> {
    // Busca todas as avaliações recebidas por um usuário específico
    List<AvaliacaoModel> findByIdUsuarioDestinatario(Integer idUsuarioDestinatario);
}
