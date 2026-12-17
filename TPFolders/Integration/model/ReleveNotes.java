package model;

import java.util.ArrayList;

public class ReleveNotes implements Evaluable {
    private final Etudiant etudiant;
    private final String annee;
    private final ArrayList<Inscription> inscriptions = new ArrayList<>();

    public ReleveNotes(Etudiant etudiant, String annee) {
        this.etudiant = etudiant;
        this.annee = annee;
        for (Inscription i : etudiant.getInscriptions()) {
            if (i.getAnneeUniversitaire().equals(annee) && i.getStatut().equals("VALIDE")) {
                inscriptions.add(i);
            }
        }
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public String getAnnee() {
        return annee;
    }

    public ArrayList<Inscription> getInscriptions() {
        return new ArrayList<>(inscriptions);
    }

    public Inscription trouverInscription(Cours c) {
        for (Inscription i : inscriptions) {
            if (i.getCours() == c) {
                return i;
            }
        }
        return null;
    }

    public boolean estComplet() {
        if (etudiant.getParcours() == null) {
            return false;
        }
        for (Cours c : etudiant.getParcours().getCours()) {
            Inscription i = trouverInscription(c);
            if (i == null) {
                return false;
            }
            if (!i.estComplete()) {
                return false;
            }
        }
        return true;
    }

    public double calculerMoyenne() {
        if (!estComplet()) {
            return -1;
        }
        double somme = 0;
        int totalCoef = 0;
        for (Cours c : etudiant.getParcours().getCours()) {
            Inscription i = trouverInscription(c);
            somme = somme + i.calculerMoyenne() * c.getCoefficient();
            totalCoef = totalCoef + c.getCoefficient();
        }
        if (totalCoef == 0) {
            return -1;
        }
        return somme / totalCoef;
    }

    public boolean estAdmis() {
        if (!estComplet()) {
            return false;
        }
        return calculerMoyenne() >= 10;
    }
}
