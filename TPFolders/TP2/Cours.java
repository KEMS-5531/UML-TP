public class Cours {

    private String code;
    private String intitule;
    private int coefficient;
    private Enseignant enseignant;

    public Cours(String code, String intitule, int coefficient, Enseignant enseignant) {

        if (enseignant == null) {
            throw new IllegalArgumentException("Enseignant obligatoire.");
        }

        if (coefficient <= 0) {
            throw new IllegalArgumentException("Coefficient doit etre positif.");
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



    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public void setCoefficient(int coefficient) {
        if (coefficient <= 0) {
            throw new IllegalArgumentException("Coefficient doit etre positif.");
        }
        this.coefficient = coefficient;
    }

    public void setEnseignant(Enseignant enseignant) {
        if (enseignant == null) {
            throw new IllegalArgumentException("Enseignant obligatoire.");
        }
        this.enseignant = enseignant;
    }


    
    public void afficherCours() {
        System.out.println(code + " - " + intitule + " | Coefficient : " + coefficient);
        System.out.print("Enseignant : ");
        enseignant.afficher();
    }
}
