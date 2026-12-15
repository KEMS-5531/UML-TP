public class Enseignant {

    private String id;
    private String nom;
    private String prenom;
    private String specialite;
    private String grade;

    public Enseignant(String id, String nom, String prenom, String specialite, String grade) {

        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.specialite = specialite;
        this.grade = grade;
    }



    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getSpecialite() {
        return specialite;
    }

    public String getGrade() {
        return grade;
    }



    public void afficher() {
        System.out.println(id + " - " + nom + " " + prenom);
    }
    
}
