package com.distribuidos.aval.entity;

import jakarta.persistence.*;


@Entity
@Table(name = "restaurantes")
public class Restaurante {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nome;

    @Column(columnDefinition = "TEXT")
    private String endereco;

    @Column(name = "tipo_cozinha")
    private String tipoCozinha;

    // Campo atualizado via consistência eventual
    @Column(name = "media_avaliacoes", scale = 1)
    private Double mediaAvaliacoes = 0.0;

    // Construtor padrão obrigatório para o JPA
    public Restaurante() {}

    // Getters e Setters Manuais
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getTipoCozinha() { return tipoCozinha; }
    public void setTipoCozinha(String tipoCozinha) { this.tipoCozinha = tipoCozinha; }

    public Double getMediaAvaliacoes() { return mediaAvaliacoes; }
    public void setMediaAvaliacoes(Double mediaAvaliacoes) { this.mediaAvaliacoes = mediaAvaliacoes; }
}