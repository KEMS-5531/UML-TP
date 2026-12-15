public class Main {
    public static void main(String[] args) {
        Etudiant etudiant1 = new Etudiant("P001", "Rakoto", "Jean", "rakoto@mail.com", "0123456789",
                "E001", "L2", "GLBD");
        Etudiant etudiant2 = new Etudiant("P002", "Rabe", "Marie", "rabe@mail.com", "0987654321",
                "E002", "L2", "IAD");

        Enseignant enseignant1 = new Enseignant("P003", "Rakotomalala", "Luc", "rakoto@ens.com", "0111222333",
                "Java", "Professeur");
        Enseignant enseignant2 = new Enseignant("P004", "Randria", "Ana", "randria@ens.com", "0444555666",
                "BDD", "Maitre de conferences");

        etudiant1.ajouterInscription("Java");
        etudiant1.ajouterInscription("UML");
        enseignant1.ajouterDepartement("Informatique");
        enseignant1.ajouterDepartement("IA");

        etudiant1.afficher();
        System.out.println();
        etudiant2.afficher();
        System.out.println();
        enseignant1.afficher();
        System.out.println();
        enseignant2.afficher();
    }
}
