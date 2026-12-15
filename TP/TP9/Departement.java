import java.util.ArrayList;
import java.util.List;

public class Departement {
    private String nom;
    private final List<Enseignant> enseignants = new ArrayList<>();

    public Departement(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public void ajouterEnseignant(Enseignant e) {
        if (e == null) return;
        if (!enseignants.contains(e)) {
            enseignants.add(e);
        }
    }

    public void retirerEnseignant(Enseignant e) {
        enseignants.remove(e);
    }

    public List<Enseignant> getEnseignants() {
        return new ArrayList<>(enseignants);
    }

    public void afficher() {
        System.out.println("Departement : " + nom + " (" + enseignants.size() + " enseignant(s))");
        for (Enseignant e : enseignants) {
            System.out.println("  - " + e.getNom() + " " + e.getPrenom());
        }
    }
}
