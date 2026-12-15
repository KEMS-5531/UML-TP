import java.util.ArrayList;
import java.util.List;

public class Etudiant {

    private String matricule;
    private String nom;
    private String parcours;

    private List<Inscription> inscriptions = new ArrayList<>();


    public Etudiant(String matricule, String nom, String parcours) {

        this.matricule = matricule;
        this.nom = nom;
        this.parcours = parcours;


    }


    public String getMatricule() {
        return matricule;
    }

    public String getNom() {
        return nom;
    }

    public String getParcours() {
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

    
}
