package com.example.my_concerts_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "faixas_setlist")
public class FaixaSetlist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_show", nullable = false)
    private Show show;

    @Column(nullable=false, length=255)
    private String nomeFaixa;

    private Integer ordemFaixa;

    // getters e setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Show getShow() { return show; }
    public void setShow(Show show) { this.show = show; }
    public String getNomeFaixa() { return nomeFaixa; }
    public void setNomeFaixa(String nomeFaixa) { this.nomeFaixa = nomeFaixa; }
    public Integer getOrdemFaixa() { return ordemFaixa; }
    public void setOrdemFaixa(Integer ordemFaixa) { this.ordemFaixa = ordemFaixa; }
}
