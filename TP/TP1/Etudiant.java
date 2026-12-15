import java.util.ArrayList;
import java.util.List;

public class Etudiant extends Personne {
    private String matricule;
    private String niveau;
    private String parcours;
    private List<String> inscriptions;

    public Etudiant(String identifiant, String nom, String prenom, String email, String telephone,
                    String matricule, String niveau, String parcours) {
        super(identifiant, nom, prenom, email, telephone);
        this.matricule = matricule;
        this.niveau = niveau;
        this.parcours = parcours;
        this.inscriptions = new ArrayList<>();
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public String getParcours() {
        return parcours;
    }

    public void setParcours(String parcours) {
        this.parcours = parcours;
    }

    public List<String> getInscriptions() {
        return new ArrayList<>(inscriptions);
    }

    public void ajouterInscription(String cours) {
        if (cours != null && !inscriptions.contains(cours)) {
            inscriptions.add(cours);
        }
    }

    @Override
    public void afficher() {
        System.out.println("=== ETUDIANT ===");
        System.out.println("Identifiant : " + identifiant);
        System.out.println("Nom : " + nom + " " + prenom);
        System.out.println("Email : " + email);
        System.out.println("Telephone : " + telephone);
        System.out.println("Matricule : " + matricule);
        System.out.println("Niveau : " + niveau);
        System.out.println("Parcours : " + parcours);
        System.out.println("Inscriptions : " + inscriptions);
    }
}
