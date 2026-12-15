public class Main {
        public static void main(String[] args) {

                Etudiant e1 = new Etudiant("P001", "Rakoto", "Jean", "rakoto@mail.com", "0340000001",
                                "E001", "L2", "GLBD");
                e1.ajouterInscription("JAVA01");

                Etudiant e2 = new Etudiant("P002", "Rabe", "Marie", "rabe@mail.com", "0340000002",
                                "E002", "L2", "IAD");
                e2.ajouterInscription("UML01");
                


                Enseignant ens1 = new Enseignant("P003", "Rakotomalala", "Paul", "paul@mail.com", "0340000003",
                                "Java", "Maitre de conferences");

                Enseignant ens2 = new Enseignant("P004", "Randria", "Luc", "luc@mail.com", "0340000004",
                                "BDD", "Assistant");


                                
                e1.afficher();
                e2.afficher();
                ens1.afficher();
                ens2.afficher();

                
        }
}
