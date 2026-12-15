public class Note {
    private double valeur;
    private final Evaluation evaluation;

    public Note(double valeur, Evaluation evaluation) {
        this.evaluation = evaluation;
        setValeur(valeur);
    }

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {
        if (Double.isNaN(valeur) || Double.isInfinite(valeur) || valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La note doit etre comprise entre 0 et 20.");
        }
        this.valeur = valeur;
    }

    public Evaluation getEvaluation() {
        return evaluation;
    }

    @Override
    public String toString() {
        return evaluation.getCode() + "=" + valeur;
    }
}
