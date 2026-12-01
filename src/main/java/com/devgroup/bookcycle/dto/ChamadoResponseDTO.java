package com.devgroup.bookcycle.dto;

import com.devgroup.bookcycle.model.ChamadoModel;
import com.devgroup.bookcycle.model.users.AnexoVisualModel;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class ChamadoResponseDTO {

    private Integer idChamado;
    private Integer idSuporte;
    private Integer idPedido;
    private String tipoSolicitacao;
    private String descricao;
    private String status;
    private LocalDate dataAbertura;
    private LocalDate dataFechamento;
    private String prioridade;
    private List<String> imagens;

    public ChamadoResponseDTO(ChamadoModel chamado) {
        this.idChamado = chamado.getIdChamado();
        this.idSuporte = chamado.getSuporte() != null ? chamado.getSuporte().getId_usuario() : null;
        this.idPedido = chamado.getPedido() != null ? chamado.getPedido().getId_pedido() : null;
        this.tipoSolicitacao = chamado.getTipoSolicitacao();
        this.descricao = chamado.getDescricao();
        this.status = chamado.getStatus();
        this.dataAbertura = chamado.getDataAbertura();
        this.dataFechamento = chamado.getDataFechamento();
        this.prioridade = chamado.getPrioridade();
        this.imagens = chamado.getAnexos()
                .stream()
                .map(AnexoVisualModel::getImagem)
                .collect(Collectors.toList());
    }

    public ChamadoResponseDTO() {
    }

    public ChamadoResponseDTO(Integer idChamado, Integer idSuporte, Integer idPedido, String tipoSolicitacao, String descricao, String status, LocalDate dataAbertura, LocalDate dataFechamento, String prioridade, List<String> imagens) {
        this.idChamado = idChamado;
        this.idSuporte = idSuporte;
        this.idPedido = idPedido;
        this.tipoSolicitacao = tipoSolicitacao;
        this.descricao = descricao;
        this.status = status;
        this.dataAbertura = dataAbertura;
        this.dataFechamento = dataFechamento;
        this.prioridade = prioridade;
        this.imagens = imagens;
    }

    public Integer getIdChamado() {
        return idChamado;
    }

    public void setIdChamado(Integer idChamado) {
        this.idChamado = idChamado;
    }

    public Integer getIdSuporte() {
        return idSuporte;
    }

    public void setIdSuporte(Integer idSuporte) {
        this.idSuporte = idSuporte;
    }

    public Integer getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Integer idPedido) {
        this.idPedido = idPedido;
    }

    public String getTipoSolicitacao() {
        return tipoSolicitacao;
    }

    public void setTipoSolicitacao(String tipoSolicitacao) {
        this.tipoSolicitacao = tipoSolicitacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDate dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public LocalDate getDataFechamento() {
        return dataFechamento;
    }

    public void setDataFechamento(LocalDate dataFechamento) {
        this.dataFechamento = dataFechamento;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public List<String> getImagens() {
        return imagens;
    }

    public void setImagens(List<String> imagens) {
        this.imagens = imagens;
    }
}