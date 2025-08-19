package com.musicaplataform.modelos;

import com.musicaplataform.classifica.Classifica;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Audio implements Classifica {
        private String titulo;
        private double duracao;
        private int totalReproducao;
        private int curtidas = 0;


    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getDuracao() {
        return duracao;
    }

    public void setDuracao(double duracao) {
        this.duracao = duracao;
    }

    public int getTotalReproducao() {
        return totalReproducao;
    }

    public void setTotalReproducao(int totalReproducao) {
        this.totalReproducao = totalReproducao;
    }

    public int getCurtidas() {
        return curtidas;
    }

    public void setCurtidas(int curtidas) {
        this.curtidas = curtidas;
    }

    public void reproduzir() {
        System.out.println("Tocando o audio");
    }

    public int curtir(int curtida) {
        return this.curtidas += curtida;
    }

    @Override
    public int getClasifica() {
        return this.curtidas + this.totalReproducao;
    }
}