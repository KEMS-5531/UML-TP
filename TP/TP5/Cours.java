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

    public String getIntitule() {
        return intitule;
    }

    public void ajouterEvaluation(String codeEval, String type, int coefficient) {
        if (codeEval == null || codeEval.isEmpty()) {
            throw new IllegalArgumentException("Le code de l'evaluation ne peut pas etre vide.");
        }
        if (type == null || type.isEmpty()) {
            throw new IllegalArgumentException("Le type ne peut pas etre vide.");
        }
        if (coefficient <= 0) {
            throw new IllegalArgumentException("Le coefficient doit etre positif.");
        }
        for (Evaluation e : listeEvaluations) {
            if (e.getCode().equals(codeEval)) {
                throw new IllegalArgumentException("Une evaluation avec ce code existe deja.");
            }
        }
        listeEvaluations.add(new Evaluation(codeEval, type, coefficient));
    }

    public List<Evaluation> getListeEvaluations() {
        return List.copyOf(listeEvaluations);
    }

    public int getNombreEvaluations() {
        return listeEvaluations.size();
    }

    public void afficherEvaluations() {
        System.out.println("Cours : " + code + " - " + intitule + " (" + listeEvaluations.size()
                + " evaluation(s))");
        for (Evaluation e : listeEvaluations) {
            System.out.println("  - " + e);
        }
    }
}
