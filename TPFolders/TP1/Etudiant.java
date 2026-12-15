import java.util.ArrayList;
import java.util.List;

public class Etudiant extends Personne {

    private String matricule;
    private String niveau;
    private String parcours;
    private List<String> inscriptions = new ArrayList<>();


    public Etudiant(String id, String nom, String prenom, String email, String telephone,
                    String matricule, String niveau, String parcours) {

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

    public String getParcours() {
        return parcours;
    }

    public List<String> getInscriptions() {
        return new ArrayList<>(inscriptions);
    }


    public void ajouterInscription(String cours) {
        inscriptions.add(cours);
    }



    @Override
    public void afficher() {
        System.out.println("Etudiant : " + getNom() + " " + getPrenom()
                + " | Matricule : " + matricule + " | Niveau : " + niveau
                + " | Parcours : " + parcours);
    }
    
}
