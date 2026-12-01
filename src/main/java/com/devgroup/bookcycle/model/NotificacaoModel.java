package com.devgroup.bookcycle.model;

import com.devgroup.bookcycle.model.users.UsuarioModel;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Entity
@Table(name = "notificacao")
public class NotificacaoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_notificacao")
    private Integer idNotificacao;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_remetente", nullable = false)
    private UsuarioModel remetente;

    @JsonIgnoreProperties({"notificacoes", "livrosFavoritos", "hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_destinatario", nullable = false)
    private UsuarioModel destinatario;

    @Column(columnDefinition = "TEXT")
    private String texto;

    @CreationTimestamp // O Spring preenche automaticamente com a data atual
    @Column(name = "data_envio", nullable = false, updatable = false)
    private LocalDate dataEnvio;

    public NotificacaoModel() {
    }

    public NotificacaoModel(Integer idNotificacao, UsuarioModel remetente, UsuarioModel destinatario, String texto, LocalDate dataEnvio) {
        this.idNotificacao = idNotificacao;
        this.remetente = remetente;
        this.destinatario = destinatario;
        this.texto = texto;
        this.dataEnvio = dataEnvio;
    }

    // Gere os Getters e Setters
    public Integer getIdNotificacao() { return idNotificacao; }
    public void setIdNotificacao(Integer idNotificacao) { this.idNotificacao = idNotificacao; }
    public UsuarioModel getRemetente() { return remetente; }
    public void setRemetente(UsuarioModel remetente) { this.remetente = remetente; }
    public UsuarioModel getDestinatario() { return destinatario; }
    public void setDestinatario(UsuarioModel destinatario) { this.destinatario = destinatario; }
    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }
    public LocalDate getDataEnvio() { return dataEnvio; }
    public void setDataEnvio(LocalDate dataEnvio) { this.dataEnvio = dataEnvio; }

}
