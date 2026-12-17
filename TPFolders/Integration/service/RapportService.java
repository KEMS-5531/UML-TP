package service;

import model.Cours;
import model.Etudiant;
import model.Inscription;
import model.ReleveNotes;

public class RapportService {
    public void imprimer(ReleveNotes releve) {
        Etudiant e = releve.getEtudiant();
        System.out.println("INSI University - RELEVE DE NOTES");
        System.out.println("Annee : " + releve.getAnnee() + " | " + e.getMatricule() + " "
                + e.getNom() + " | L2 " + e.getParcours().getNom());
        if (!releve.estComplet()) {
            System.out.println("Resultat incomplet : notes manquantes");
            return;
        }
        System.out.println("Matiere        Coef.     Note      Points");
        double totalPoints = 0;
        int totalCoef = 0;
        for (Cours c : e.getParcours().getCours()) {
            Inscription i = releve.trouverInscription(c);
            double note = i.calculerMoyenne();
            double points = note * c.getCoefficient();
            totalPoints = totalPoints + points;
            totalCoef = totalCoef + c.getCoefficient();
            System.out.println(c.getIntitule() + "           " + c.getCoefficient() + "        "
                    + note + "        " + points);
        }
        System.out.println("Total           " + totalCoef + "                 " + totalPoints);
        String decision = "AJOURNE";
        if (releve.estAdmis()) {
            decision = "ADMIS";
        }
        System.out.println("Moyenne : "
                + String.format("%.2f", releve.calculerMoyenne()).replace('.', ',')
                + "/20     Decision : " + decision);
    }
}
