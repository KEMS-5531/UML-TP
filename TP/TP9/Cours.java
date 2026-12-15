import java.util.ArrayList;
import java.util.List;

public class Cours {
    private String code;
    private String intitule;
    private int coefficient;
    private Enseignant enseignant;
    private final List<Evaluation> evaluations = new ArrayList<>();
    private final List<Parcours> parcours = new ArrayList<>();

    public Cours(String code, String intitule, int coefficient, Enseignant enseignant) {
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

    public void ajouterEvaluation(Evaluation e) {
        if (e != null && !evaluations.contains(e)) {
            evaluations.add(e);
        }
    }

    public List<Evaluation> getEvaluations() {
        return new ArrayList<>(evaluations);
    }

    public boolean contientEvaluation(Evaluation e) {
        return e != null && evaluations.contains(e);
    }

    public void ajouterParcours(Parcours p) {
        if (p != null && !parcours.contains(p)) {
            parcours.add(p);
        }
    }

    public List<Parcours> getParcours() {
        return new ArrayList<>(parcours);
    }
}
