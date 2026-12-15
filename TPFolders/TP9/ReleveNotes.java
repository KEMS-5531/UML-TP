import java.util.ArrayList;
import java.util.List;

public class ReleveNotes implements Evaluable {
    private Etudiant etudiant;
    private String annee;
    private List<Inscription> inscriptions = new ArrayList<>();

    public ReleveNotes(Etudiant etudiant, String annee) {
        this.etudiant = etudiant;
        this.annee = annee;
    }

    public Etudiant getEtudiant() {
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
        if (!i.getEtudiant().getMatricule().equals(etudiant.getMatricule())
                || !i.getAnneeUniversitaire().equals(annee)) {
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
        List<Cours> coursRequis = etudiant.getParcours().getCours();
        if (coursRequis.isEmpty()) {
            return false;
        }
        for (int i = 0; i < coursRequis.size(); i++) {
            boolean trouve = false;
            for (int j = 0; j < inscriptions.size(); j++) {
                if (inscriptions.get(j).getCours().getCode()
                        .equals(coursRequis.get(i).getCode())) {
                    trouve = true;
                }
            }
            if (!trouve) {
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
