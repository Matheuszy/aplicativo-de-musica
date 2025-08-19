package com.musicaplataform.main;


import com.musicaplataform.modelos.Musica;
import com.musicaplataform.modelos.Podcast;



public class App {
    public static void main(String[] args) {
        // Criando uma música
        Musica musica = new Musica();
        musica.setTitulo("Bohemian Rhapsody");
        musica.setCantores("Queen");
        musica.reproduzir();
        musica.reproduzir();
        musica.curtir(5);

        System.out.println("Música: " + musica.getTitulo());
        System.out.println("Cantor: " + musica.getCantores());
        System.out.println("Classificação: " + musica.getClassificacao());
        System.out.println();

        // Criando um podcast
        Podcast podcast = new Podcast();
        podcast.setTitulo("Java Talks");
        podcast.setDescricao("Podcast sobre Java e Programação");
        podcast.setQuantidadeDeEpisodios(5);
        podcast.curtir(7);
        podcast.curtir(9);
        podcast.curtir(4);

        System.out.println("Podcast: " + podcast.getTitulo());
        System.out.println("Descrição: " + podcast.getDescricao());
        System.out.println("Classificação: " + podcast.getClassificacao());
    }
}
