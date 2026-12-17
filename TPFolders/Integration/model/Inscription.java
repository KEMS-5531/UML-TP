package model;

import java.util.ArrayList;

public class Inscription implements Evaluable {
    private final Etudiant etudiant;
    private final Cours cours;
    private String anneeUniversitaire;
    private String statut;
    private final ArrayList<Note> notes = new ArrayList<>();

    public Inscription(Etudiant etudiant, Cours cours, String anneeUniversitaire) {
        this.etudiant = etudiant;
        this.cours = cours;
        this.anneeUniversitaire = anneeUniversitaire;
        this.statut = "VALIDE";
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public Cours getCours() {
        return cours;
    }

    public String getAnneeUniversitaire() {
        return anneeUniversitaire;
    }

    public String getStatut() {
        return statut;
    }

    public ArrayList<Note> getNotes() {
        return new ArrayList<>(notes);
    }

    public Note trouverNote(Evaluation e) {
        for (Note n : notes) {
            if (n.getEvaluation() == e) {
                return n;
            }
        }
        return null;
    }

    public void ajouterNote(Evaluation e, double valeur) {
        if (e == null) {
            System.out.println("Refus : evaluation nulle");
            return;
        }
        if (!cours.contientEvaluation(e)) {
            System.out.println("Refus : evaluation etrangere au cours " + cours.getCode());
            return;
        }
        if (!(valeur >= 0 && valeur <= 20)) {
            System.out.println("Refus : note hors intervalle [0,20]");
            return;
        }
        if (trouverNote(e) != null) {
            System.out.println("Refus : note deja saisie pour " + e.getCode());
            return;
        }
        notes.add(new Note(valeur, e));
    }

    public void modifierNote(Evaluation e, double valeur) {
        if (e == null) {
            System.out.println("Refus : evaluation nulle");
            return;
        }
        if (!cours.contientEvaluation(e)) {
            System.out.println("Refus : evaluation etrangere au cours " + cours.getCode());
            return;
        }
        if (!(valeur >= 0 && valeur <= 20)) {
            System.out.println("Refus : note hors intervalle [0,20]");
            return;
        }
        Note n = trouverNote(e);
        if (n == null) {
            System.out.println("Refus : aucune note a modifier pour " + e.getCode());
            return;
        }
        n.setValeur(valeur);
    }

    public boolean estComplete() {
        if (cours.getNombreEvaluations() == 0) {
            return false;
        }
        for (Evaluation e : cours.getEvaluations()) {
            if (trouverNote(e) == null) {
                return false;
            }
        }
        return true;
    }

    public double calculerMoyenne() {
        if (!estComplete()) {
            return -1;
        }
        double somme = 0;
        int totalCoef = 0;
        for (Evaluation e : cours.getEvaluations()) {
            Note n = trouverNote(e);
            somme = somme + n.getValeur() * e.getCoefficient();
            totalCoef = totalCoef + e.getCoefficient();
        }
        if (totalCoef == 0) {
            return -1;
        }
        return somme / totalCoef;
    }

    public boolean estAdmis() {
        if (!estComplete()) {
            return false;
        }
        return calculerMoyenne() >= 10;
    }
}
