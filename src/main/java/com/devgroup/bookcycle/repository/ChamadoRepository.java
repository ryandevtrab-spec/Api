package com.devgroup.bookcycle.repository;

import com.devgroup.bookcycle.model.ChamadoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChamadoRepository extends JpaRepository<ChamadoModel, Integer> {
    @Query("SELECT DISTINCT c FROM ChamadoModel c LEFT JOIN FETCH c.anexos")
    List<ChamadoModel> findAllComAnexos();
}
