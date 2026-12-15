import java.util.ArrayList;
import java.util.List;

public class Cours {
    private String code;
    private String intitule;
    private int coefficient;
    private List<Parcours> parcours = new ArrayList<>();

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

    public void afficherCours() {
        System.out.println(code + " - " + intitule + " | Coefficient : " + coefficient);
        for (int i = 0; i < parcours.size(); i++) {
            System.out.println("  Parcours : " + parcours.get(i).getNom());
        }
    }
}
