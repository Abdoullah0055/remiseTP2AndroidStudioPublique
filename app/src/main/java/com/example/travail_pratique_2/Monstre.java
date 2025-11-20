package com.example.travail_pratique_2;

import java.io.Serializable;

public class Monstre extends Personnage implements Serializable {

    public enum Type { GENTIL, MECHANT }
    private String race;
    private Type type;

    public String getRace() { return race; }
    public void setRace(String race) { this.race = race; }

    public Type getType() { return type; }
    public void setType(Type type) { this.type = type; }

    public Monstre(String race, Type type, int id) {
        super("monstre" + id, 1, 1);
        this.race = race;
        this.type = type;
    }

    @Override
    public int attaquer(int puissance) {
        if(type == Type.GENTIL || munitions <= 0) return 0;
        utiliserMunitions(1);
        return 1; // degats fixes
    }

    @Override
    public String afficherEtat() {
        return nom + " " + type + " " + race + " sante " + sante + " munitions " + munitions;
    }
}
