package com.devgroup.bookcycle.dto;

import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public class ChamadoRequestDTO {

    private Integer idSuporte;
    private Integer idPedido;
    private String tipoSolicitacao;
    private String descricao;
    private String prioridade;
    private List<MultipartFile> imagens;
    // Getters e Setters
    public Integer getIdSuporte() { return idSuporte; }
    public void setIdSuporte(Integer idSuporte) { this.idSuporte = idSuporte; }
    public Integer getIdPedido() { return idPedido; }
    public void setIdPedido(Integer idPedido) { this.idPedido = idPedido; }
    public String getTipoSolicitacao() { return tipoSolicitacao; }
    public void setTipoSolicitacao(String tipoSolicitacao) { this.tipoSolicitacao = tipoSolicitacao; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getPrioridade() { return prioridade; }
    public void setPrioridade(String prioridade) { this.prioridade = prioridade; }
    public List<MultipartFile> getImagens() { return imagens; }
    public void setImagens(List<MultipartFile> imagens) { this.imagens = imagens; }
}
