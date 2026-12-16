public class Main {
    public static void main(String[] args) {

        Cours java = new Cours("JAVA01", "Java", 3);
        Cours uml = new Cours("UML01", "UML", 2);
        Cours bdd = new Cours("BDD01", "BDD", 2);

        java.ajouterEvaluation("TP", "TP", 1);
        java.ajouterEvaluation("EXAM", "Examen", 2);

        
        uml.ajouterEvaluation("TP", "TP", 1);
        uml.ajouterEvaluation("EXAM", "Examen", 2);


        bdd.ajouterEvaluation("TP", "TP", 1);
        bdd.ajouterEvaluation("EXAM", "Examen", 2);



        System.out.println("");
        System.out.println("Java : " + java.getNombreEvaluations() + " evaluations");
        System.out.println("UML : " + uml.getNombreEvaluations() + " evaluations");
        System.out.println("BDD : " + bdd.getNombreEvaluations() + " evaluations");


        try {
            java.ajouterEvaluation("TP", "TP", 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Refuse : " + e.getMessage());
        }


        try {
            java.ajouterEvaluation("AUTRE", "Autre", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Refuse : " + e.getMessage());
        }

    }
}
