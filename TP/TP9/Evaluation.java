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
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return code.equals(((Evaluation) o).code);
    }

    @Override
    public int hashCode() {
        return code.hashCode();
    }
}
