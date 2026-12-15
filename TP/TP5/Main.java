public class Main {
    public static void main(String[] args) {
        Cours java = new Cours("JAVA01", "Programmation Java");
        Cours uml = new Cours("UML01", "Conception UML");
        Cours bdd = new Cours("BDD01", "Bases de donnees");

        java.ajouterEvaluation("TP", "TP", 1);
        java.ajouterEvaluation("EXAM", "Examen", 2);

        uml.ajouterEvaluation("TP", "TP", 1);
        uml.ajouterEvaluation("EXAM", "Examen", 2);

        bdd.ajouterEvaluation("TP", "TP", 1);
        bdd.ajouterEvaluation("EXAM", "Examen", 2);

        java.afficherEvaluations();
        System.out.println();
        uml.afficherEvaluations();
        System.out.println();
        bdd.afficherEvaluations();
        System.out.println();

        System.out.println("Nombre evaluations Java : " + java.getNombreEvaluations());

        try {
            java.ajouterEvaluation("TP", "TP", 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Doublon refuse : " + e.getMessage());
        }
    }
}
