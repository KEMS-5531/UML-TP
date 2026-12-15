import java.util.ArrayList;
import java.util.List;

public class Enseignant extends Personne {
    private String specialite;
    private String grade;
    private List<String> departements;

    public Enseignant(String identifiant, String nom, String prenom, String email, String telephone,
                      String specialite, String grade) {
        super(identifiant, nom, prenom, email, telephone);
        this.specialite = specialite;
        this.grade = grade;
        this.departements = new ArrayList<>();
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public List<String> getDepartements() {
        return new ArrayList<>(departements);
    }

    public void ajouterDepartement(String departement) {
        if (departement != null && !departements.contains(departement)) {
            departements.add(departement);
        }
    }

    @Override
    public void afficher() {
        System.out.println("=== ENSEIGNANT ===");
        System.out.println("Identifiant : " + identifiant);
        System.out.println("Nom : " + nom + " " + prenom);
        System.out.println("Email : " + email);
        System.out.println("Telephone : " + telephone);
        System.out.println("Specialite : " + specialite);
        System.out.println("Grade : " + grade);
        System.out.println("Departements : " + departements);
    }
}
