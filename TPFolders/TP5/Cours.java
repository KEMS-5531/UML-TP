import java.util.ArrayList;
import java.util.List;

public class Cours {

    private String code;
    private String intitule;
    private int coefficient;

    private List<Evaluation> evaluations = new ArrayList<>();


    public Cours(String code, String intitule, int coefficient) {

        if (coefficient <= 0) {
            throw new IllegalArgumentException("Coefficient doit etre positif.");
        }


        this.code = code;
        this.intitule = intitule;
        this.coefficient = coefficient;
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

    public List<Evaluation> getEvaluations() {
        return new ArrayList<>(evaluations);
    }

    public int getNombreEvaluations() {
        return evaluations.size();
    }



    public void ajouterEvaluation(String code, String type, int coefficient) {

        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("Code obligatoire.");
        }

        for (int i = 0; i < evaluations.size(); i++) {
            if (evaluations.get(i).getCode().equals(code)) {
                throw new IllegalArgumentException("Evaluation deja existante.");
            }
        }

        
        evaluations.add(new Evaluation(code, type, coefficient));
    }
}
