public class Evaluation {
    private String code;
    private String type;
    private int coefficient;

    public Evaluation(String code, String type, int coefficient) {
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

    @Override
    public boolean equals(Object autre) {
        if (this == autre) return true;
        if (autre == null || getClass() != autre.getClass()) return false;
        Evaluation e = (Evaluation) autre;
        return code.equals(e.code);
    }

    @Override
    public int hashCode() {
        return code.hashCode();
    }

    @Override
    public String toString() {
        return code + " (" + type + ") coef=" + coefficient;
    }
}
