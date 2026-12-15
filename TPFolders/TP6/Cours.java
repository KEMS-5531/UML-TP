import java.util.ArrayList;
import java.util.List;

public class Cours {
    private String code;
    private String intitule;
    private int coefficient;
    private List<String> parcours = new ArrayList<>();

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

    public void ajouterParcours(String nomParcours) {
        if (nomParcours != null && !parcours.contains(nomParcours)) {
            parcours.add(nomParcours);
        }
    }

    public boolean estDansParcours(String nomParcours) {
        return parcours.contains(nomParcours);
    }

    public List<String> getParcours() {
        return new ArrayList<>(parcours);
    }
}
