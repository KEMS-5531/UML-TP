import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Inscription implements Evaluable {
    private Etudiant etudiant;
    private Cours cours;
    private LocalDate dateInscription;
    private String anneeUniversitaire;
    private String statut;
    private List<Note> notes = new ArrayList<>();

    public Inscription(Etudiant etudiant, Cours cours, String anneeUniversitaire) {
        if (etudiant == null || cours == null || anneeUniversitaire == null
                || anneeUniversitaire.isEmpty()) {
            throw new IllegalArgumentException("Champs obligatoires.");
        }
        this.etudiant = etudiant;
        this.cours = cours;
        this.dateInscription = LocalDate.now();
        this.anneeUniversitaire = anneeUniversitaire;
        this.statut = "En cours";
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public Cours getCours() {
        return cours;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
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

    public boolean valider() {
        if (!etudiant.getParcours().contientCours(cours)) {
            throw new IllegalStateException("Cours hors parcours.");
        }
        statut = "Validee";
        return true;
    }

    public void annuler() {
        statut = "Annulee";
    }

    public void ajouterNote(Evaluation e, double valeur) {
        if (e == null) {
            throw new IllegalArgumentException("Evaluation obligatoire.");
        }
        if (!cours.contientEvaluation(e)) {
            throw new IllegalArgumentException("Evaluation etrangere au cours.");
        }
        for (int i = 0; i < notes.size(); i++) {
            if (notes.get(i).getEvaluation().getCode().equals(e.getCode())) {
                throw new IllegalArgumentException("Note deja existante.");
            }
        }
        notes.add(new Note(valeur, e));
    }

    public void modifierNote(Evaluation e, double valeur) {
        if (e == null) {
            throw new IllegalArgumentException("Evaluation obligatoire.");
        }
        if (!cours.contientEvaluation(e)) {
            throw new IllegalArgumentException("Evaluation etrangere au cours.");
        }
        for (int i = 0; i < notes.size(); i++) {
            if (notes.get(i).getEvaluation().getCode().equals(e.getCode())) {
                notes.get(i).setValeur(valeur);
                return;
            }
        }
        throw new IllegalArgumentException("Aucune note pour cette evaluation.");
    }

    public boolean estComplete() {
        List<Evaluation> evaluations = cours.getEvaluations();
        if (evaluations.size() == 0) {
            return false;
        }
        for (int i = 0; i < evaluations.size(); i++) {
            boolean trouve = false;
            for (int j = 0; j < notes.size(); j++) {
                if (notes.get(j).getEvaluation().getCode()
                        .equals(evaluations.get(i).getCode())) {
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
        if (!estComplete()) {
            throw new IllegalStateException("Inscription incomplete.");
        }
        double points = 0;
        double coefficients = 0;
        for (int i = 0; i < notes.size(); i++) {
            Note n = notes.get(i);
            points = points + n.getValeur() * n.getEvaluation().getCoefficient();
            coefficients = coefficients + n.getEvaluation().getCoefficient();
        }
        return points / coefficients;
    }

    public boolean estAdmis() {
        if (!estComplete()) {
            return false;
        }
        return calculerMoyenne() >= 10;
    }

    public void supprimerNotes() {
        notes.clear();
    }
}
