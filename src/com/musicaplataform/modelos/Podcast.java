package com.musicaplataform.modelos;

import com.musicaplataform.classifica.Classifica;

public class Podcast extends Audio implements Classifica {
    private String descricao;
    private String paricipantes;
    private int quantidadeDeEpisodios;
    private int duracaoPorEpisodio;
    private int duracaoPorTemporada;


    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getParicipantes() {
        return paricipantes;
    }

    public void setParicipantes(String paricipantes) {
        this.paricipantes = paricipantes;
    }

    public int getQuantidadeDeEpisodios() {
        return quantidadeDeEpisodios;
    }

    public void setQuantidadeDeEpisodios(int quantidadeDeEpisodios) {
        this.quantidadeDeEpisodios = quantidadeDeEpisodios;
    }

    public int getDuracaoPorEpisodio() {
        return duracaoPorEpisodio;
    }

    public void setDuracaoPorEpisodio(int duracaoPorEpisodio) {
        this.duracaoPorEpisodio = duracaoPorEpisodio;
    }

    public int getDuracaoPorTemporada() {
        return duracaoPorTemporada;
    }

    public void setDuracaoPorTemporada(int duracaoPorTemporada) {
        this.duracaoPorTemporada = duracaoPorTemporada;
    }

    public int getsomaDuracaoPorTemporada() {
        return this.duracaoPorEpisodio * quantidadeDeEpisodios;
    }

    public int getClassificacao() {
        // Podcast: curtidas * quantidade de episódios
        return getCurtidas() * getQuantidadeDeEpisodios();
    }


}
