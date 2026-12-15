import java.util.ArrayList;
import java.util.List;

public class Cours {
    private String code;
    private String intitule;
    private final List<Parcours> listeParcours = new ArrayList<>();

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

    public List<Parcours> getListeParcours() {
        return new ArrayList<>(listeParcours);
    }

    public void ajouterParcours(Parcours parcours) {
        if (parcours != null && !listeParcours.contains(parcours)) {
            listeParcours.add(parcours);
        }
    }

    public void supprimerParcours(Parcours parcours) {
        listeParcours.remove(parcours);
    }

    @Override
    public String toString() {
        return code + " - " + intitule;
    }
}
