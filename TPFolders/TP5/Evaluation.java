public class Evaluation {

    private String code;
    private String type;
    private int coefficient;


    public Evaluation(String code, String type, int coefficient) {

        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("Code obligatoire.");
        }
        
        if (coefficient <= 0) {
            throw new IllegalArgumentException("Coefficient doit etre positif.");
        }


        this.code = code;
        this.type = type;
        this.coefficient = coefficient;
    }


    
    public String getCode() {
        return code;
    }

    public String getType() {
        return type;
    }

    public int getCoefficient() {
        return coefficient;
    }
}
