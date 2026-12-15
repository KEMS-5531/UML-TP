public class Enseignant extends Personne {

    private String specialite;
    private String grade;

    public Enseignant(String id, String nom, String prenom, String email, String telephone,
                      String specialite, String grade) {

        super(id, nom, prenom, email, telephone);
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
        System.out.println("Enseignant : " + getNom() + " " + getPrenom()
                + " | Specialite : " + specialite + " | Grade : " + grade);
    }
    
}
