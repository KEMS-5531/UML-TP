import java.util.ArrayList;
import java.util.List;

public class Cours {
    private String code;
    private String intitule;
    private final List<Evaluation> listeEvaluations = new ArrayList<>();

    public Cours(String code, String intitule) {
        this.code = code;
        this.intitule = intitule;
    }

    public String getCode() {
        return code;
    }

    public void ajouterEvaluation(Evaluation e) {
        if (e != null && !listeEvaluations.contains(e)) {
            listeEvaluations.add(e);
        }
    }

    public List<Evaluation> getListeEvaluations() {
        return new ArrayList<>(listeEvaluations);
    }

    public boolean contientEvaluation(Evaluation e) {
        return e != null && listeEvaluations.contains(e);
    }
}
