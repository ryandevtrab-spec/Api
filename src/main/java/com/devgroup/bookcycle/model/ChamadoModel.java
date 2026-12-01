package com.devgroup.bookcycle.model;

import com.devgroup.bookcycle.model.users.AnexoVisualModel;
import com.devgroup.bookcycle.model.users.SuporteModel;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "chamado")
public class ChamadoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_chamado")
    private Integer idChamado;

    // Assumindo que SuporteModel estenda UsuarioModel
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_suporte")
    private SuporteModel suporte;

    // O SQL menciona idPedido INT, então ligamos ao PedidoModel
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pedido")
    private PedidoModel pedido;

    @Column(name = "tipo_solicitacao", nullable = false, length = 100)
    private String tipoSolicitacao;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Column(nullable = false, length = 50)
    private String status;

    @Column(name = "data_abertura", nullable = false)
    private LocalDate dataAbertura;

    @Column(name = "data_fechamento")
    private LocalDate dataFechamento;

    @Column(length = 30)
    private String prioridade;

    // Relacionamento com os anexos visuais
    @OneToMany(mappedBy = "chamado", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AnexoVisualModel> anexos = new ArrayList<>();

    public ChamadoModel() {
    }

    // Adicione o construtor com parâmetros e os Getters e Setters
    public Integer getIdChamado() { return idChamado; }
    public void setIdChamado(Integer idChamado) { this.idChamado = idChamado; }
    public SuporteModel getSuporte() { return suporte; }
    public void setSuporte(SuporteModel suporte) { this.suporte = suporte; }
    public PedidoModel getPedido() { return pedido; }
    public void setPedido(PedidoModel pedido) { this.pedido = pedido; }
    public String getTipoSolicitacao() { return tipoSolicitacao; }
    public void setTipoSolicitacao(String tipoSolicitacao) { this.tipoSolicitacao = tipoSolicitacao; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDate getDataAbertura() { return dataAbertura; }
    public void setDataAbertura(LocalDate dataAbertura) { this.dataAbertura = dataAbertura; }
    public LocalDate getDataFechamento() { return dataFechamento; }
    public void setDataFechamento(LocalDate dataFechamento) { this.dataFechamento = dataFechamento; }
    public String getPrioridade() { return prioridade; }
    public void setPrioridade(String prioridade) { this.prioridade = prioridade; }
    public List<AnexoVisualModel> getAnexos() { return anexos; }
    public void setAnexos(List<AnexoVisualModel> anexos) { this.anexos = anexos; }

}
