public class Main {
    public static void main(String[] args) {

        Cours java = new Cours("JAVA01", "Java", 3);
        Cours uml = new Cours("UML01", "UML", 2);
        Cours bdd = new Cours("BDD01", "BDD", 2);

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
        arsb.afficherCours();
        iad.afficherCours();

        
        System.out.println("");
        System.out.println("Meme objet Java : " + (glbd.getCours().get(0) == iad.getCours().get(0)));

        arsb.supprimerCours(bdd);

        System.out.println("ARSB contient BDD : " + arsb.contientCours(bdd));
        bdd.afficherCours();
    }
}
