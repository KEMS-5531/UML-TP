public class Main {
    public static void main(String[] args) {
        Enseignant enseignantJava = new Enseignant("ENS001", "Rakotomalala", "Luc", "Java");
        Enseignant enseignantBdd = new Enseignant("ENS002", "Randria", "Ana", "BDD");
        Enseignant enseignantUml = new Enseignant("ENS003", "Ramanantsoa", "Tia", "UML");

        Cours java01 = new Cours("JAVA01", "Programmation Java", 3, enseignantJava);
        Cours uml01 = new Cours("UML01", "Conception UML", 2, enseignantUml);
        Cours bdd01 = new Cours("BDD01", "Bases de donnees", 2, enseignantBdd);

        java01.afficherCours();
        uml01.afficherCours();
        bdd01.afficherCours();
    }
}
