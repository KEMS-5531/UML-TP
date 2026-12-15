import java.util.ArrayList;
import java.util.List;

public class Parcours {
    private String nom;
    private final List<Cours> cours = new ArrayList<>();

    public Parcours(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public void ajouterCours(Cours c) {
        if (c != null && !cours.contains(c)) {
            cours.add(c);
        }
    }

    public List<Cours> getCours() {
        return new ArrayList<>(cours);
    }

    public boolean contientCours(Cours c) {
        return c != null && cours.contains(c);
    }
}
