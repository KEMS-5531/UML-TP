import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Etudiant {
    private String matricule;
    private String nom;
    private String parcours;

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

    @Override
    public String toString() {
        return matricule + " - " + nom + " (" + parcours + ")";
    }
}
