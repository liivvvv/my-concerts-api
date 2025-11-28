package com.example.my_concerts_api.dto;

import com.example.my_concerts_api.model.ShowStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ShowResponse {
    private Long id;
    private String titulo;
    private LocalDate data;
    private String descricao;
    private ShowStatus status;
    private Long idArtista;
    private Long idLocal;
    private BigDecimal precoIngresso;
    private Integer avaliacao;
    private String observacoes;

    // getters e setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public ShowStatus getStatus() { return status; }
    public void setStatus(ShowStatus status) { this.status = status; }
    public Long getIdArtista() { return idArtista; }
    public void setIdArtista(Long idArtista) { this.idArtista = idArtista; }
    public Long getIdLocal() { return idLocal; }
    public void setIdLocal(Long idLocal) { this.idLocal = idLocal; }
    public BigDecimal getPrecoIngresso() { return precoIngresso; }
    public void setPrecoIngresso(BigDecimal precoIngresso) { this.precoIngresso = precoIngresso; }
    public Integer getAvaliacao() { return avaliacao; }
    public void setAvaliacao(Integer avaliacao) { this.avaliacao = avaliacao; }
    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
}
