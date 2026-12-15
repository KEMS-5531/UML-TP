import java.util.ArrayList;
import java.util.List;

public class Departement {

    private String nom;
    private List<Enseignant> enseignants = new ArrayList<>();

    public Departement(String nom) {
        this.nom = nom;
    }



    public String getNom() {
        return nom;
    }



    public void ajouterEnseignant(Enseignant e) {

        if (e == null) {
            throw new IllegalArgumentException("Enseignant obligatoire.");
        }

        if (enseignants.contains(e)) {
            throw new IllegalArgumentException("Enseignant deja present.");
        }
        enseignants.add(e);
    }


    public void retirerEnseignant(Enseignant e) {
        if (e == null) {
            throw new IllegalArgumentException("Enseignant obligatoire.");
        }
        enseignants.remove(e);
    }


    public int getNombreEnseignants() {
        return enseignants.size();
    }


    public void afficherEnseignants() {
        System.out.println("Departement : " + nom);
        for (int i = 0; i < enseignants.size(); i++) {
            enseignants.get(i).afficher();
        }
    }
    
}
