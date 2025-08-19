package com.musicaplataform.modelos;

import com.musicaplataform.classifica.Classifica;

public class Musica extends Audio implements Classifica {
    private String cantores;

    public String getCantores() {
        return cantores;
    }

    public void setCantores(String cantores) {
        this.cantores = cantores;
    }
    public int getClassificacao() {
        // Música: curtidas + reproduções
        return getCurtidas() + getTotalReproducao();
    }

}
