public class Main {
    public static void main(String[] args) {

        Enseignant ensJava = new Enseignant("ENS001", "Rakotomalala", "Paul", "Java", "Maitre de conferences");
        Enseignant ensUml = new Enseignant("ENS003", "Ramanantsoa", "Nina", "UML", "Assistant");
        Enseignant ensBdd = new Enseignant("ENS002", "Randria", "Luc", "BDD", "Assistant");


        Cours java = new Cours("JAVA01", "Java", 3, ensJava);
        Cours uml = new Cours("UML01", "UML", 2, ensUml);
        Cours bdd = new Cours("BDD01", "BDD", 2, ensBdd);

        System.out.println("");
        java.afficherCours();
        uml.afficherCours();
        bdd.afficherCours();



        try {
            new Cours("TEST01", "Test", 0, ensJava);
        } catch (IllegalArgumentException e) {
            System.out.println("Refuse : " + e.getMessage());
        }



        try {
            new Cours("TEST02", "Test", 1, null);
        } catch (IllegalArgumentException e) {
            System.out.println("Refuse : " + e.getMessage());
        }
        
    }
}
