import java.util.ArrayList;
import java.util.List;

public class Etudiant extends Personne {
    private String matricule;
    private String niveau;
    private String parcours;
    private final List<Inscription> inscriptions = new ArrayList<>();

    public Etudiant(String identifiant, String nom, String prenom, String matricule, String niveau, String parcours) {
        super(identifiant, nom, prenom);
        this.matricule = matricule;
        this.niveau = niveau;
        this.parcours = parcours;
    }

    public String getMatricule() {
        return matricule;
    }

    public String getNiveau() {
        return niveau;
    }

    public String getParcours() {
        return parcours;
    }

    public List<Inscription> getInscriptions() {
        return new ArrayList<>(inscriptions);
    }

    public void ajouterInscription(Inscription i) {
        if (i != null) {
            inscriptions.add(i);
        }
    }

    @Override
    public void afficher() {
        System.out.println("Etudiant : " + matricule + " - " + getNom() + " " + getPrenom()
                + " | " + niveau + " | " + parcours);
    }
}
