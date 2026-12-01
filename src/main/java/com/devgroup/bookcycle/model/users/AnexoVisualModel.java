package com.devgroup.bookcycle.model.users;

import com.devgroup.bookcycle.model.ChamadoModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;


@Entity
@Table(name = "anexo_visual")
public class AnexoVisualModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_anexo")
    private Integer idAnexo;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_chamado", nullable = false)
    private ChamadoModel chamado;

    @Column(nullable = false, length = 255)
    private String imagem;

    public AnexoVisualModel() {
    }

    public AnexoVisualModel(Integer idAnexo, ChamadoModel chamado, String imagem) {
        this.idAnexo = idAnexo;
        this.chamado = chamado;
        this.imagem = imagem;
    }

    // Getters e Setters
    public Integer getIdAnexo() { return idAnexo; }
    public void setIdAnexo(Integer idAnexo) { this.idAnexo = idAnexo; }
    public ChamadoModel getChamado() { return chamado; }
    public void setChamado(ChamadoModel chamado) { this.chamado = chamado; }
    public String getImagem() { return imagem; }
    public void setImagem(String imagem) { this.imagem = imagem; }

}
