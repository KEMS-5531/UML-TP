import java.util.ArrayList;
import java.util.List;

public class Inscription {
    private String etudiant;
    private final Cours cours;
    private final List<Note> listeNotes = new ArrayList<>();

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

    public List<Note> getListeNotes() {
        return new ArrayList<>(listeNotes);
    }

    public void ajouterNote(Evaluation e, double valeur) {
        if (e == null) {
            throw new IllegalArgumentException("L'evaluation ne peut pas etre vide.");
        }
        if (!cours.contientEvaluation(e)) {
            throw new IllegalArgumentException("L'evaluation n'appartient pas a ce cours.");
        }
        for (Note n : listeNotes) {
            if (n.getEvaluation().equals(e)) {
                throw new IllegalArgumentException("Une note existe deja pour cette evaluation.");
            }
        }
        listeNotes.add(new Note(valeur, e));
    }

    public void modifierNote(Evaluation e, double valeur) {
        if (e == null) {
            throw new IllegalArgumentException("L'evaluation ne peut pas etre vide.");
        }
        for (Note n : listeNotes) {
            if (n.getEvaluation().equals(e)) {
                n.setValeur(valeur);
                return;
            }
        }
        throw new IllegalArgumentException("Aucune note pour cette evaluation.");
    }

    public boolean estComplete() {
        if (listeNotes.isEmpty()) {
            return false;
        }
        for (Evaluation e : cours.getListeEvaluations()) {
            boolean trouve = false;
            for (Note n : listeNotes) {
                if (n.getEvaluation().equals(e)) {
                    trouve = true;
                    break;
                }
            }
            if (!trouve) {
                return false;
            }
        }
        return true;
    }

    public double calculerMoyenne() {
        if (!estComplete()) {
            throw new IllegalStateException("L'inscription est incomplete, impossible de calculer la moyenne.");
        }
        double sommePoints = 0;
        double sommeCoefs = 0;
        for (Note n : listeNotes) {
            sommePoints += n.getValeur() * n.getEvaluation().getCoefficient();
            sommeCoefs += n.getEvaluation().getCoefficient();
        }
        return sommePoints / sommeCoefs;
    }

    @Override
    public String toString() {
        return "Inscription[" + etudiant + " -> " + cours.getCode() + "]";
    }
}
