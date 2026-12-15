import java.util.ArrayList;
import java.util.List;

public class ReleveNotes implements Evaluable {

    private String etudiant;
    private String annee;
    private List<Inscription> inscriptions = new ArrayList<>();

    public ReleveNotes(String etudiant, String annee) {

        this.etudiant = etudiant;
        this.annee = annee;
    }



    public String getEtudiant() {
        return etudiant;
    }

    public String getAnnee() {
        return annee;
    }

    public List<Inscription> getInscriptions() {
        return new ArrayList<>(inscriptions);
    }



    public void ajouterInscription(Inscription i) {

        if (i == null) {
            throw new IllegalArgumentException("Inscription obligatoire.");
        }

        if (!i.getEtudiant().equals(etudiant) || !i.getAnneeUniversitaire().equals(annee)) {
            throw new IllegalArgumentException("Inscription hors releve.");
        }


        inscriptions.add(i);
    }


    public boolean estComplet() {

        if (inscriptions.isEmpty()) {
            return false;
        }

        for (int i = 0; i < inscriptions.size(); i++) {

            if (!inscriptions.get(i).estComplete()) {
                return false;
            }

        }

        return true;
    }


    public double calculerMoyenne() {

        if (!estComplet()) {
            throw new IllegalStateException("Releve incomplet.");
        }


        double points = 0;
        double coefficients = 0;

        for (int i = 0; i < inscriptions.size(); i++) {
            Inscription inscription = inscriptions.get(i);
            points = points + inscription.calculerMoyenne()
                    * inscription.getCours().getCoefficient();
            coefficients = coefficients + inscription.getCours().getCoefficient();
        }


        return points / coefficients;
    }


    
    public boolean estAdmis() {
        if (!estComplet()) {
            return false;
        }
        return calculerMoyenne() >= 10;
    }
}
