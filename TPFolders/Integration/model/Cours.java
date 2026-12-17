package model;

import java.util.ArrayList;

public class Cours {
    private String code;
    private String intitule;
    private int coefficient;
    private Enseignant enseignant;
    private final ArrayList<Evaluation> evaluations = new ArrayList<>();

    public Cours(String code, String intitule, int coefficient, Enseignant enseignant) {
        this.code = code;
        this.intitule = intitule;
        if (coefficient <= 0) {
            System.out.println("Refus : coefficient non positif pour " + code);
            this.coefficient = 0;
        } else {
            this.coefficient = coefficient;
        }
        if (enseignant == null) {
            System.out.println("Refus : enseignant nul pour " + code);
            this.enseignant = null;
        } else {
            this.enseignant = enseignant;
        }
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
        String nomEnseignant = "Aucun";
        if (enseignant != null) {
            nomEnseignant = enseignant.getNom() + " " + enseignant.getPrenom();
        }
        System.out.println("Cours : " + code + " | " + intitule + " | coef " + coefficient
                + " | Enseignant : " + nomEnseignant);
    }

    public ArrayList<Evaluation> getEvaluations() {
        return new ArrayList<>(evaluations);
    }

    public int getNombreEvaluations() {
        return evaluations.size();
    }

    public boolean contientEvaluation(Evaluation e) {
        return evaluations.contains(e);
    }

    public Evaluation ajouterEvaluation(String code, String type, int coefficient) {
        if (coefficient <= 0) {
            System.out.println("Refus : coefficient evaluation non positif");
            return null;
        }
        for (Evaluation e : evaluations) {
            if (e.getCode().equals(code)) {
                System.out.println("Refus : evaluation " + code + " deja dans " + this.code);
                return null;
            }
        }
        Evaluation e = new Evaluation(code, type, coefficient);
        evaluations.add(e);
        return e;
    }
}
