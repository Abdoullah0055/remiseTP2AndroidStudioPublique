package com.example.travail_pratique_2;

import java.io.Serializable;

public abstract class Personnage implements Ijeu, Serializable {

    protected String nom;
    protected int sante;
    protected int munitions;

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public int getSante() { return sante; }
    public void setSante(int sante) { this.sante = sante; }

    public int getMunitions() { return munitions; }
    public void setMunitions(int munitions) { this.munitions = munitions; }

    public Personnage(String nom, int sante, int munitions) {
        this.nom = nom;
        this.sante = sante;
        this.munitions = munitions;
    }

    public boolean estVivant() { return sante > 0; } // verifie si vivant

    public void perdreSante(int degats) {
        sante -= degats;
        if(sante < 0) sante = 0; // limite a 0
    }

    public void utiliserMunitions(int quantite) {
        munitions -= quantite;
        if(munitions < 0) munitions = 0; // limite a 0
    }
}
