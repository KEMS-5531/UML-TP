import java.util.ArrayList;
import java.util.List;

public class ReleveNotes implements Evaluable {
    private String etudiant;
    private String annee;
    private final List<Inscription> listeInscriptions = new ArrayList<>();

    public ReleveNotes(String etudiant, String annee) {
        this.etudiant = etudiant;
        this.annee = annee;
    }

    public void ajouterInscription(Inscription i) {
        if (i != null) {
            listeInscriptions.add(i);
        }
    }

    public List<Inscription> getListeInscriptions() {
        return new ArrayList<>(listeInscriptions);
    }

    @Override
    public double calculerMoyenne() {
        if (listeInscriptions.isEmpty()) {
            throw new IllegalStateException("Releve vide.");
        }
        double moyenne = 0;
        int compte = 0;
        for (Inscription i : listeInscriptions) {
            try {
                moyenne += i.calculerMoyenne();
                compte++;
            } catch (IllegalStateException ignore) {
            }
        }
        if (compte == 0) {
            throw new IllegalStateException("Aucune inscription complete.");
        }
        return moyenne / compte;
    }

    @Override
    public boolean estAdmis() {
        try {
            return calculerMoyenne() >= 10;
        } catch (IllegalStateException e) {
            return false;
        }
    }

    @Override
    public String toString() {
        return "ReleveNotes[" + etudiant + " | " + annee + "]";
    }
}
