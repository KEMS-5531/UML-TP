public class Note {

    private double valeur;

    public Note(double valeur) {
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
}
