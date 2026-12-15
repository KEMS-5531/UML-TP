public class Main {
    public static void main(String[] args) {
        Cours java = new Cours("JAVA01", "Programmation Java");
        Cours uml = new Cours("UML01", "Conception UML");
        Cours bdd = new Cours("BDD01", "Bases de donnees");

        Parcours glbd = new Parcours("GLBD");
        Parcours arsb = new Parcours("ARSB");
        Parcours iad = new Parcours("IAD");

        glbd.ajouterCours(java);
        glbd.ajouterCours(uml);
        glbd.ajouterCours(bdd);

        arsb.ajouterCours(java);
        arsb.ajouterCours(bdd);

        iad.ajouterCours(java);
        iad.ajouterCours(uml);
        iad.ajouterCours(bdd);

        glbd.afficherCours();
        System.out.println();
        arsb.afficherCours();
        System.out.println();
        iad.afficherCours();
        System.out.println();

        System.out.println("GLBD contient UML ? " + glbd.contientCours(uml));
        System.out.println("ARSB contient UML ? " + arsb.contientCours(uml));
    }
}
