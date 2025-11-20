package com.example.travail_pratique_2;

import java.io.Serializable;

public class Heros extends Personnage implements Serializable {

    public enum Genre { HOMME, FEMME, NON_SPECIFIE }
    private Genre genre;

    public Genre getGenre() { return genre; }
    public void setGenre(Genre genre) { this.genre = genre; }

    public Heros(String nom, Genre genre) {
        super(nom, 10, 10);
        this.genre = genre;
    }

    @Override
    public int attaquer(int puissance) {
        if(puissance < 1 || puissance > 3 || puissance > munitions) return 0;
        utiliserMunitions(puissance);
        return (int)(Math.random() * puissance) + 1; // degats aleatoires
    }

    @Override
    public String afficherEtat() {
        String titre;
        switch(genre) {
            case HOMME: titre = "heros"; break;
            case FEMME: titre = "heroine"; break;
            default: titre = "magnifique";
        }
        return titre + " " + nom + " a " + sante + " sante et " + munitions + " munitions";
    }
}
