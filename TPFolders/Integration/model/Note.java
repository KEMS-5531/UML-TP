package model;

public class Note {
    private double valeur;
    private final Evaluation evaluation;

    public Note(double valeur, Evaluation evaluation) {
        this.valeur = valeur;
        this.evaluation = evaluation;
    }

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {
        this.valeur = valeur;
    }

    public Evaluation getEvaluation() {
        return evaluation;
    }
}
