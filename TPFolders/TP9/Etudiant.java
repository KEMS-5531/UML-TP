import java.util.ArrayList;
import java.util.List;

public class Etudiant extends Personne {
    private String matricule;
    private String niveau;
    private Parcours parcours;
    private List<Inscription> inscriptions = new ArrayList<>();

    public Etudiant(String id, String nom, String prenom, String email, String telephone,
                    String matricule, String niveau, Parcours parcours) {
        super(id, nom, prenom, email, telephone);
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

    public Parcours getParcours() {
        return parcours;
    }

    public List<Inscription> getInscriptions() {
        return new ArrayList<>(inscriptions);
    }

    public void ajouterInscription(Inscription inscription) {
        inscriptions.add(inscription);
    }

    public void retirerInscription(Inscription inscription) {
        inscriptions.remove(inscription);
    }

    @Override
    public void afficher() {
        System.out.println("Etudiant : " + getNom() + " " + getPrenom()
                + " | Matricule : " + matricule + " | Niveau : " + niveau
                + " | Parcours : " + parcours.getNom());
    }
}
