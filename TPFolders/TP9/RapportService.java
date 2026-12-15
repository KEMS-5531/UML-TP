public class RapportService {
    public void imprimer(ReleveNotes releve) {
        Etudiant etudiant = releve.getEtudiant();

        System.out.println("INSI University - RELEVE DE NOTES");
        System.out.println("Annee : " + releve.getAnnee() + " | " + etudiant.getMatricule()
                + " " + etudiant.getNom() + " | " + etudiant.getNiveau()
                + " " + etudiant.getParcours().getNom());

        if (!releve.estComplet()) {
            System.out.println("Resultat incomplet.");
            return;
        }

        System.out.println("Matiere\t\tCoef.\tNote\tPoints");
        double totalPoints = 0;
        int totalCoefficients = 0;

        for (int i = 0; i < releve.getInscriptions().size(); i++) {
            Inscription inscription = releve.getInscriptions().get(i);
            Cours c = inscription.getCours();
            double note = inscription.calculerMoyenne();
            double points = note * c.getCoefficient();

            totalPoints = totalPoints + points;
            totalCoefficients = totalCoefficients + c.getCoefficient();

            String noteTexte = "" + note;
            if (note == (int) note) {
                noteTexte = "" + (int) note;
            } else {
                noteTexte = noteTexte.replace('.', ',');
            }

            String pointsTexte = "" + points;
            if (points == (int) points) {
                pointsTexte = "" + (int) points;
            } else {
                pointsTexte = pointsTexte.replace('.', ',');
            }

            System.out.println(c.getIntitule() + "\t\t" + c.getCoefficient()
                    + "\t" + noteTexte + "\t" + pointsTexte);
        }

        String totalTexte = "" + totalPoints;
        if (totalPoints == (int) totalPoints) {
            totalTexte = "" + (int) totalPoints;
        } else {
            totalTexte = totalTexte.replace('.', ',');
        }

        System.out.println("Total\t\t" + totalCoefficients + "\t\t" + totalTexte);

        double moyenne = releve.calculerMoyenne();
        int centiemes = (int) (moyenne * 100 + 0.5);
        int entier = centiemes / 100;
        int reste = centiemes % 100;
        String decimal = "" + reste;
        if (reste < 10) {
            decimal = "0" + reste;
        }

        String decision = "AJOURNE";
        if (releve.estAdmis()) {
            decision = "ADMIS";
        }

        System.out.println("Moyenne : " + entier + "," + decimal
                + "/20     Decision : " + decision);
    }
}
