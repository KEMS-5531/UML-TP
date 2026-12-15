public abstract class Personne {
    protected String identifiant;
    protected String nom;
    protected String prenom;

    public Personne(String identifiant, String nom, String prenom) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.prenom = prenom;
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

    public abstract void afficher();
}
