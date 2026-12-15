public class Enseignant extends Personne {
    private String specialite;
    private String grade;

    public Enseignant(String identifiant, String nom, String prenom, String specialite, String grade) {
        super(identifiant, nom, prenom);
        this.specialite = specialite;
        this.grade = grade;
    }

    public String getSpecialite() {
        return specialite;
    }

    public String getGrade() {
        return grade;
    }

    @Override
    public void afficher() {
        System.out.println("Enseignant : " + getIdentifiant() + " - " + getNom() + " " + getPrenom()
                + " | " + specialite + " | " + grade);
    }
}
