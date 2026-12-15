public class Note {

    private double valeur;
    private Evaluation evaluation;

    public Note(double valeur, Evaluation evaluation) {

        if (evaluation == null) {
            throw new IllegalArgumentException("Evaluation obligatoire.");
        }


        this.evaluation = evaluation;
        setValeur(valeur);
    }


    public double getValeur() {
        return valeur;
    }


    public void setValeur(double valeur) {

        if (valeur != valeur || valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("Note entre 0 et 20.");
        }


        this.valeur = valeur;
    }


    
    public Evaluation getEvaluation() {
        return evaluation;
    }
}
