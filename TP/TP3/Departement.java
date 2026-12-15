import java.util.ArrayList;
import java.util.List;

public class Departement {
    private String nom;
    private final List<Enseignant> listeEnseignants = new ArrayList<>();

    public Departement(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public void ajouterEnseignant(Enseignant enseignant) {
        if (enseignant == null) {
            throw new IllegalArgumentException("L'enseignant ne peut pas etre vide.");
        }
        if (listeEnseignants.contains(enseignant)) {
            throw new IllegalArgumentException("Cet enseignant est deja dans ce departement.");
        }
        listeEnseignants.add(enseignant);
    }

    public void retirerEnseignant(Enseignant enseignant) {
        if (enseignant == null) {
            throw new IllegalArgumentException("L'enseignant ne peut pas etre vide.");
        }
        listeEnseignants.remove(enseignant);
    }

    public int getNombreEnseignants() {
        return listeEnseignants.size();
    }

    public void afficherEnseignants() {
        System.out.println("Departement : " + nom + " (" + getNombreEnseignants() + " enseignant(s))");
        for (Enseignant enseignant : listeEnseignants) {
            System.out.println("  - " + enseignant);
        }
    }
}
