public class Enseignant {
    private String identifiant;
    private String nom;
    private String prenom;

    public Enseignant(String identifiant, String nom, String prenom) {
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

    @Override
    public String toString() {
        return identifiant + " - " + nom + " " + prenom;
    }

    @Override
    public boolean equals(Object autre) {
        if (this == autre) return true;
        if (autre == null || getClass() != autre.getClass()) return false;
        Enseignant e = (Enseignant) autre;
        return identifiant.equals(e.identifiant);
    }

    @Override
    public int hashCode() {
        return identifiant.hashCode();
    }
}
