import java.util.ArrayList;
import java.util.List;

public class Inscription implements Evaluable {

    private String etudiant;
    private Cours cours;
    private String anneeUniversitaire;
    private List<Note> notes = new ArrayList<>();

    public Inscription(String etudiant, Cours cours, String anneeUniversitaire) {

        if (etudiant == null || etudiant.isEmpty() || cours == null
                || anneeUniversitaire == null || anneeUniversitaire.isEmpty()) {
            throw new IllegalArgumentException("Champs obligatoires.");
        }


        this.etudiant = etudiant;
        this.cours = cours;
        this.anneeUniversitaire = anneeUniversitaire;
    }



    public String getEtudiant() {
        return etudiant;
    }

    public Cours getCours() {
        return cours;
    }

    public String getAnneeUniversitaire() {
        return anneeUniversitaire;
    }

    public List<Note> getNotes() {
        return new ArrayList<>(notes);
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
    
}
