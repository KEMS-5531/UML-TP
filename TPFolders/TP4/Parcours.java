import java.util.ArrayList;
import java.util.List;

public class Parcours {

    private String nom;
    private List<Cours> cours = new ArrayList<>();


    public Parcours(String nom) {
        this.nom = nom;
    }


    public String getNom() {
        return nom;
    }


    public List<Cours> getCours() {
        return new ArrayList<>(cours);
    }


    public void ajouterCours(Cours c) {
        if (c == null) {
            throw new IllegalArgumentException("Cours obligatoire.");
        }
        if (!cours.contains(c)) {
            cours.add(c);
            c.ajouterParcours(this);
        }
    }


    public void supprimerCours(Cours c) {

        if (c == null) {
            throw new IllegalArgumentException("Cours obligatoire.");
        }

        if (cours.remove(c)) {
            c.retirerParcours(this);
        }
    }


    public boolean contientCours(Cours c) {
        return cours.contains(c);
    }


    public void afficherCours() {
        
        System.out.println("Parcours : " + nom);

        for (int i = 0; i < cours.size(); i++) {
            System.out.println("  " + cours.get(i).getCode() + " - " + cours.get(i).getIntitule());
        }
    }
}
