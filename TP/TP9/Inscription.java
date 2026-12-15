import java.util.ArrayList;
import java.util.List;

public class Inscription {
    private final Etudiant etudiant;
    private final Cours cours;
    private final String anneeUniversitaire;
    private String statut;
    private final List<Note> notes = new ArrayList<>();

    public Inscription(Etudiant etudiant, Cours cours, String anneeUniversitaire) {
        this.etudiant = etudiant;
        this.cours = cours;
        this.anneeUniversitaire = anneeUniversitaire;
        this.statut = "En cours";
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

    public List<Note> getNotes() {
        return new ArrayList<>(notes);
    }

    public void ajouterNote(Evaluation e, double valeur) {
        if (e == null || !cours.contientEvaluation(e)) {
            throw new IllegalArgumentException("Evaluation invalide pour ce cours.");
        }
        for (Note n : notes) {
            if (n.getEvaluation().equals(e)) {
                throw new IllegalArgumentException("Note deja presente.");
            }
        }
        notes.add(new Note(valeur, e));
    }

    public boolean estComplete() {
        if (notes.isEmpty()) return false;
        for (Evaluation e : cours.getEvaluations()) {
            boolean ok = false;
            for (Note n : notes) {
                if (n.getEvaluation().equals(e)) { ok = true; break; }
            }
            if (!ok) return false;
        }
        return true;
    }

    public double calculerMoyenne() {
        if (!estComplete()) throw new IllegalStateException("Incomplete.");
        double pts = 0;
        double coefs = 0;
        for (Note n : notes) {
            pts += n.getValeur() * n.getEvaluation().getCoefficient();
            coefs += n.getEvaluation().getCoefficient();
        }
        return pts / coefs;
    }

    public boolean estAdmis() {
        try { return calculerMoyenne() >= 10; } catch (IllegalStateException e) { return false; }
    }
}
