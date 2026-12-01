package com.devgroup.bookcycle.model.users;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "suporte")
@PrimaryKeyJoinColumn(name = "id_usuario")
public class SuporteModel extends UsuarioModel {

    private String departamento;

    public SuporteModel() {
    }
    public SuporteModel(String departamento) {
        this.departamento = departamento;
    }


    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
}