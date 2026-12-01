package com.devgroup.bookcycle.repository.users;

import com.devgroup.bookcycle.model.users.UsuarioModel;
import feign.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioModel,Integer> {
    @Query("SELECT COUNT(u) > 0 FROM UsuarioModel u WHERE u.email = :email")
    boolean existsByEmail(@Param("email") String email);
    //------------------------------------------------------------------------------------------------------------------
    @Query("SELECT COUNT(u) > 0 FROM UsuarioModel u WHERE u.cpf = :cpf")
    boolean existsByCpf(@Param("cpf") String cpf);
    //------------------------------------------------------------------------------------------------------------------
    @Query("SELECT COUNT(u) > 0 FROM UsuarioModel u WHERE u.cnpj = :cnpj")
    boolean existsByCnpj(@Param("cnpj") String cnpj);
    //------------------------------------------------------------------------------------------------------------------
    Optional<UsuarioModel> findByEmail(String email);

}
