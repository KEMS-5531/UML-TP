public class Main {
    public static void main(String[] args) {
        Enseignant enseignant = new Enseignant("ENS001", "Rakotomalala", "Luc");

        Departement info = new Departement("Informatique");
        Departement ia = new Departement("IA");

        info.ajouterEnseignant(enseignant);
        ia.ajouterEnseignant(enseignant);

        info.afficherEnseignants();
        System.out.println();
        ia.afficherEnseignants();
        System.out.println();

        info.retirerEnseignant(enseignant);

        System.out.println("Apres retrait du departement Informatique :");
        info.afficherEnseignants();
        System.out.println();
        ia.afficherEnseignants();
        System.out.println();
        System.out.println("L'enseignant existe toujours dans IA : "
                + (ia.getNombreEnseignants() == 1));
    }
}
