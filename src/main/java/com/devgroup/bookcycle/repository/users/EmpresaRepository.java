package com.devgroup.bookcycle.repository.users;

import com.devgroup.bookcycle.model.users.EmpresaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpresaRepository extends JpaRepository<EmpresaModel,Integer> {


}
