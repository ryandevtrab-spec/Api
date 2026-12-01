package com.devgroup.bookcycle.repository.users;

import com.devgroup.bookcycle.model.users.AnexoVisualModel;
import org.springframework.stereotype.Repository;

@Repository
public interface AnexoVisualRepository extends org.springframework.data.jpa.repository.JpaRepository<AnexoVisualModel, Integer> {
}
