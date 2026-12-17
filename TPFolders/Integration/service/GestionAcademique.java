package service;

import java.util.ArrayList;
import model.Cours;
import model.Departement;
import model.Enseignant;
import model.Etudiant;
import model.Inscription;
import model.Parcours;

public class GestionAcademique {
    private final ArrayList<Etudiant> etudiants = new ArrayList<>();
    private final ArrayList<Enseignant> enseignants = new ArrayList<>();
    private final ArrayList<Departement> departements = new ArrayList<>();
    private final ArrayList<Parcours> parcours = new ArrayList<>();
    private final ArrayList<Cours> cours = new ArrayList<>();
    private final ArrayList<Inscription> inscriptions = new ArrayList<>();

    public ArrayList<Etudiant> getEtudiants() {
        return new ArrayList<>(etudiants);
    }

    public ArrayList<Enseignant> getEnseignants() {
        return new ArrayList<>(enseignants);
    }

    public ArrayList<Departement> getDepartements() {
        return new ArrayList<>(departements);
    }

    public ArrayList<Parcours> getParcours() {
        return new ArrayList<>(parcours);
    }

    public ArrayList<Cours> getCours() {
        return new ArrayList<>(cours);
    }

    public ArrayList<Inscription> getInscriptions() {
        return new ArrayList<>(inscriptions);
    }

    public void ajouterEtudiant(Etudiant e) {
        if (e == null) {
            System.out.println("Refus : etudiant nul");
            return;
        }
        for (Etudiant x : etudiants) {
            if (x.getMatricule().equals(e.getMatricule())) {
                System.out.println("Refus : matricule deja existant " + e.getMatricule());
                return;
            }
        }
        etudiants.add(e);
        System.out.println("Etudiant ajoute : " + e.getMatricule());
    }

    public void ajouterEnseignant(Enseignant e) {
        if (e == null) {
            System.out.println("Refus : enseignant nul");
            return;
        }
        for (Enseignant x : enseignants) {
            if (x.getId().equals(e.getId())) {
                System.out.println("Refus : enseignant deja existant " + e.getId());
                return;
            }
        }
        enseignants.add(e);
        System.out.println("Enseignant ajoute : " + e.getId());
    }

    public void ajouterDepartement(Departement d) {
        if (d == null) {
            return;
        }
        for (Departement x : departements) {
            if (x.getNom().equals(d.getNom())) {
                System.out.println("Refus : departement deja existant " + d.getNom());
                return;
            }
        }
        departements.add(d);
    }

    public void ajouterParcours(Parcours p) {
        if (p == null) {
            return;
        }
        for (Parcours x : parcours) {
            if (x.getNom().equals(p.getNom())) {
                System.out.println("Refus : parcours deja existant " + p.getNom());
                return;
            }
        }
        parcours.add(p);
        System.out.println("Parcours ajoute : " + p.getNom());
    }

    public void ajouterCours(Cours c) {
        if (c == null) {
            System.out.println("Refus : cours nul");
            return;
        }
        if (c.getCoefficient() <= 0 || c.getEnseignant() == null) {
            System.out.println("Refus : cours invalide " + c.getCode());
            return;
        }
        for (Cours x : cours) {
            if (x.getCode().equals(c.getCode())) {
                System.out.println("Refus : cours deja existant " + c.getCode());
                return;
            }
        }
        cours.add(c);
        System.out.println("Cours ajoute : " + c.getCode());
    }

    public Etudiant rechercherEtudiant(String matricule) {
        for (Etudiant e : etudiants) {
            if (e.getMatricule().equals(matricule)) {
                return e;
            }
        }
        return null;
    }

    public Inscription inscrire(Etudiant e, Cours c, String annee) {
        if (e == null || c == null) {
            System.out.println("Refus : etudiant ou cours nul");
            return null;
        }
        if (e.getParcours() == null || !e.getParcours().getCours().contains(c)) {
            System.out.println("Refus : cours " + c.getCode() + " hors parcours de " + e.getMatricule());
            return null;
        }
        for (Inscription i : inscriptions) {
            if (i.getEtudiant() == e && i.getCours() == c
                    && i.getAnneeUniversitaire().equals(annee)) {
                System.out.println("Refus : inscription deja existante pour " + e.getMatricule()
                        + " / " + c.getCode() + " / " + annee);
                return null;
            }
        }
        Inscription ins = new Inscription(e, c, annee);
        inscriptions.add(ins);
        e.ajouterInscription(ins);
        System.out.println("Inscription creee : " + e.getMatricule() + " / " + c.getCode()
                + " / " + annee);
        return ins;
    }

    public void supprimerInscription(Inscription i) {
        if (i == null) {
            System.out.println("Refus : inscription nulle");
            return;
        }
        if (inscriptions.remove(i)) {
            System.out.println("Inscription supprimee : " + i.getEtudiant().getMatricule()
                    + " / " + i.getCours().getCode());
        } else {
            System.out.println("Refus : inscription introuvable");
        }
    }
}
