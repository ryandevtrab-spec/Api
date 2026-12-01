package com.devgroup.bookcycle.model.users;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
@Table(name = "empresa")
@PrimaryKeyJoinColumn(name = "id_usuario")
public class EmpresaModel extends UsuarioModel {


    private String cnpj;
    private String razao_social;
    private String nome_fantasia;
    @org.springframework.format.annotation.DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate data_fundacao;


    public EmpresaModel(String cnpj, String razaoSocial, String nomeFantasia, LocalDate dataFundacao) {
        this.cnpj = cnpj;
        this.razao_social = razaoSocial;
        this.nome_fantasia = nomeFantasia;
        this.data_fundacao = dataFundacao;

    }
    public EmpresaModel() {
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getRazao_social() {
        return razao_social;
    }

    public void setRazao_social(String razao_social) {
        this.razao_social = razao_social;
    }

    public String getNome_fantasia() {
        return nome_fantasia;
    }

    public void setNome_fantasia(String nome_fantasia) {
        this.nome_fantasia = nome_fantasia;
    }

    public LocalDate getData_fundacao() {
        return data_fundacao;
    }

    public void setData_fundacao(LocalDate data_fundacao) {
        this.data_fundacao = data_fundacao;
    }

}
