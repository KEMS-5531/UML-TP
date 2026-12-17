package model;

import java.util.ArrayList;

public class Parcours {
    private String nom;
    private final ArrayList<Cours> cours = new ArrayList<>();

    public Parcours(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public ArrayList<Cours> getCours() {
        return new ArrayList<>(cours);
    }

    public void ajouterCours(Cours c) {
        if (c != null && !cours.contains(c)) {
            cours.add(c);
        }
    }
}
