package model;

import java.util.ArrayList;

public class Departement {
    private String nom;
    private final ArrayList<Enseignant> enseignants = new ArrayList<>();

    public Departement(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public int getNombreEnseignants() {
        return enseignants.size();
    }

    public boolean contientEnseignant(Enseignant e) {
        return enseignants.contains(e);
    }

    public void ajouterEnseignant(Enseignant e) {
        if (e == null) {
            System.out.println("Refus : enseignant nul dans " + nom);
            return;
        }
        if (enseignants.contains(e)) {
            System.out.println("Refus : " + e.getNom() + " deja dans " + nom);
            return;
        }
        enseignants.add(e);
    }

    public void retirerEnseignant(Enseignant e) {
        if (e == null) {
            System.out.println("Refus : enseignant nul");
            return;
        }
        if (!enseignants.remove(e)) {
            System.out.println(e.getNom() + " absent de " + nom);
        }
    }

    public void afficherEnseignants() {
        System.out.println("Departement " + nom + " :");
        for (Enseignant e : enseignants) {
            e.afficher();
        }
    }
}
