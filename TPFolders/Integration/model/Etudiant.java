package model;

import java.util.ArrayList;

public class Etudiant {
    private String matricule;
    private String nom;
    private String prenom;
    private Parcours parcours;
    private final ArrayList<Inscription> inscriptions = new ArrayList<>();

    public Etudiant(String matricule, String nom, String prenom, Parcours parcours) {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.parcours = parcours;
    }

    public String getMatricule() {
        return matricule;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public Parcours getParcours() {
        return parcours;
    }

    public ArrayList<Inscription> getInscriptions() {
        return new ArrayList<>(inscriptions);
    }

    public void ajouterInscription(Inscription i) {
        if (i != null && !inscriptions.contains(i)) {
            inscriptions.add(i);
        }
    }

    public void afficher() {
        System.out.println("Etudiant : " + matricule + " | " + nom + " " + prenom
                + " | L2 | " + parcours.getNom());
    }
}
