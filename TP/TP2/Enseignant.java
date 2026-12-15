public class Enseignant {
    private String identifiant;
    private String nom;
    private String prenom;
    private String specialite;

    public Enseignant(String identifiant, String nom, String prenom, String specialite) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.prenom = prenom;
        this.specialite = specialite;
    }

    public String getIdentifiant() {
        return identifiant;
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

    @Override
    public String toString() {
        return nom + " " + prenom + " (" + specialite + ")";
    }
}
