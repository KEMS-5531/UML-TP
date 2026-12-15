public class Cours {
    private String code;
    private String intitule;
    private String parcours;

    public Cours(String code, String intitule, String parcours) {
        this.code = code;
        this.intitule = intitule;
        this.parcours = parcours;
    }

    public String getCode() {
        return code;
    }

    public String getIntitule() {
        return intitule;
    }

    public String getParcours() {
        return parcours;
    }

    @Override
    public String toString() {
        return code + " - " + intitule + " (" + parcours + ")";
    }
}
