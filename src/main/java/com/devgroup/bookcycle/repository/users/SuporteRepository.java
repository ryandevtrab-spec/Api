package com.devgroup.bookcycle.repository.users;

import com.devgroup.bookcycle.model.users.SuporteModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SuporteRepository extends JpaRepository<SuporteModel, Integer> {
}
