import java.util.ArrayList;
import java.util.List;

public class Parcours {
    private String nom;
    private final List<Cours> listeCours = new ArrayList<>();

    public Parcours(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public List<Cours> getListeCours() {
        return new ArrayList<>(listeCours);
    }

    public void ajouterCours(Cours cours) {
        if (cours == null) {
            throw new IllegalArgumentException("Le cours ne peut pas etre vide.");
        }
        if (!listeCours.contains(cours)) {
            listeCours.add(cours);
            cours.ajouterParcours(this);
        }
    }

    public void supprimerCours(Cours cours) {
        if (cours == null) {
            return;
        }
        listeCours.remove(cours);
        cours.supprimerParcours(this);
    }

    public boolean contientCours(Cours cours) {
        return cours != null && listeCours.contains(cours);
    }

    public void afficherCours() {
        System.out.println("Parcours : " + nom + " (" + listeCours.size() + " cours)");
        for (Cours cours : listeCours) {
            System.out.println("  - " + cours);
        }
    }
}
