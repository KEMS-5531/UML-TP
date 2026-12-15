import java.util.ArrayList;
import java.util.List;

public class Inscription implements Evaluable {
    private String etudiant;
    private final Cours cours;
    private final List<Double> listeNotes = new ArrayList<>();
    private final List<Evaluation> listeEvals = new ArrayList<>();

    public Inscription(String etudiant, Cours cours) {
        this.etudiant = etudiant;
        this.cours = cours;
    }

    public String getEtudiant() {
        return etudiant;
    }

    public Cours getCours() {
        return cours;
    }

    public void ajouterNote(Evaluation e, double valeur) {
        if (e == null) {
            throw new IllegalArgumentException("Evaluation nulle.");
        }
        if (!cours.contientEvaluation(e)) {
            throw new IllegalArgumentException("Evaluation etrangere au cours.");
        }
        if (Double.isNaN(valeur) || Double.isInfinite(valeur) || valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("Note invalide (0-20).");
        }
        if (listeEvals.contains(e)) {
            throw new IllegalArgumentException("Note deja presente pour cette evaluation.");
        }
        listeEvals.add(e);
        listeNotes.add(valeur);
    }

    @Override
    public double calculerMoyenne() {
        if (!estComplete()) {
            throw new IllegalStateException("Inscription incomplete.");
        }
        double points = 0;
        double coefs = 0;
        for (int i = 0; i < listeNotes.size(); i++) {
            points += listeNotes.get(i) * listeEvals.get(i).getCoefficient();
            coefs += listeEvals.get(i).getCoefficient();
        }
        return points / coefs;
    }

    public boolean estComplete() {
        if (listeNotes.isEmpty()) {
            return false;
        }
        for (Evaluation e : cours.getListeEvaluations()) {
            if (!listeEvals.contains(e)) {
                return false;
            }
        }
        return true;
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
        return "Inscription[" + etudiant + " -> " + cours.getCode() + "]";
    }
}
