package com.example.my_concerts_api.dto;

import com.example.my_concerts_api.model.ShowStatus;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class ShowRequest {
    @NotBlank
    private String titulo;

    @NotNull
    private LocalDate data;

    private String descricao;

    @NotNull
    private ShowStatus status;

    @NotNull
    private Long idArtista;

    @NotNull
    private Long idLocal;

    @DecimalMin(value = "0.0", inclusive = true)
    private BigDecimal precoIngresso;

    @Min(1)
    @Max(5)
    private Integer avaliacao;

    private String observacoes;

    // getters e setters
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
