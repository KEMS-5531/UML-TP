public class Main {
    public static void main(String[] args) {

        Enseignant ens = new Enseignant("ENS001", "Rakotomalala", "Paul", "Java", "Maitre de conferences");

        Departement informatique = new Departement("Informatique");
        Departement ia = new Departement("IA");


        informatique.ajouterEnseignant(ens);
        ia.ajouterEnseignant(ens);

        informatique.retirerEnseignant(ens);


        System.out.println("");
        System.out.println("Informatique : " + informatique.getNombreEnseignants());
        System.out.println("IA : " + ia.getNombreEnseignants());


        try {
            ia.ajouterEnseignant(ens);
        } catch (IllegalArgumentException e) {
            System.out.println("Refuse : " + e.getMessage());
        }

        try {
            ia.ajouterEnseignant(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Refuse : " + e.getMessage());
        }
        
    }
}
