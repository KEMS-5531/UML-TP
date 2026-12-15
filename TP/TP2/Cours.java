public class Cours {
    private String code;
    private String intitule;
    private int coefficient;
    private Enseignant enseignant;

    public Cours(String code, String intitule, int coefficient, Enseignant enseignant) {
        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("Le code ne peut pas etre vide.");
        }
        if (intitule == null || intitule.isEmpty()) {
            throw new IllegalArgumentException("L'intitule ne peut pas etre vide.");
        }
        if (coefficient <= 0) {
            throw new IllegalArgumentException("Le coefficient doit etre positif.");
        }
        if (enseignant == null) {
            throw new IllegalArgumentException("L'enseignant ne peut pas etre vide.");
        }
        this.code = code;
        this.intitule = intitule;
        this.coefficient = coefficient;
        this.enseignant = enseignant;
    }

    public String getCode() {
        return code;
    }

    public String getIntitule() {
        return intitule;
    }

    public int getCoefficient() {
        return coefficient;
    }

    public Enseignant getEnseignant() {
        return enseignant;
    }

    public void afficherCours() {
        System.out.println("Cours : " + code + " - " + intitule + " | Coefficient : " + coefficient
                + " | Enseignant : " + enseignant);
    }
}
