import java.util.ArrayList;
import java.util.List;

public class Cours {
    private String code;
    private String intitule;
    private int coefficient;
    private Enseignant enseignant;
    private List<Evaluation> evaluations = new ArrayList<>();
    private List<Parcours> parcours = new ArrayList<>();

    public Cours(String code, String intitule, int coefficient, Enseignant enseignant) {
        if (enseignant == null) {
            throw new IllegalArgumentException("Enseignant obligatoire.");
        }
        if (coefficient <= 0) {
            throw new IllegalArgumentException("Coefficient doit etre positif.");
        }
        this.code = code;
        this.intitule = intitule;
        this.coefficient = coefficient;
        this.enseignant = enseignant;
    }

    public String getCode() {
        return code;
    }

    public String getIntitule() {
        return intitule;
    }

    public int getCoefficient() {
        return coefficient;
    }

    public Enseignant getEnseignant() {
        return enseignant;
    }

    public List<Evaluation> getEvaluations() {
        return new ArrayList<>(evaluations);
    }

    public List<Parcours> getParcours() {
        return new ArrayList<>(parcours);
    }

    void ajouterParcours(Parcours p) {
        if (!parcours.contains(p)) {
            parcours.add(p);
        }
    }

    void retirerParcours(Parcours p) {
        parcours.remove(p);
    }

    public Evaluation ajouterEvaluation(String code, String type, int coefficient) {
        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("Code obligatoire.");
        }
        for (int i = 0; i < evaluations.size(); i++) {
            if (evaluations.get(i).getCode().equals(code)) {
                throw new IllegalArgumentException("Evaluation deja existante.");
            }
        }
        Evaluation e = new Evaluation(code, type, coefficient);
        evaluations.add(e);
        return e;
    }

    public boolean contientEvaluation(Evaluation e) {
        return evaluations.contains(e);
    }

    public Evaluation getEvaluation(String code) {
        for (int i = 0; i < evaluations.size(); i++) {
            if (evaluations.get(i).getCode().equals(code)) {
                return evaluations.get(i);
            }
        }
        return null;
    }

    public void afficherCours() {
        System.out.println(code + " - " + intitule + " | Coefficient : " + coefficient);
        System.out.println("Enseignant : " + enseignant.getNom() + " " + enseignant.getPrenom());
        System.out.println("Evaluations : " + evaluations.size());
        for (int i = 0; i < evaluations.size(); i++) {
            Evaluation e = evaluations.get(i);
            System.out.println("  " + e.getCode() + " (" + e.getType()
                    + ", coef. " + e.getCoefficient() + ")");
        }
        System.out.print("Parcours : ");
        for (int i = 0; i < parcours.size(); i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(parcours.get(i).getNom());
        }
        System.out.println();
    }
}
