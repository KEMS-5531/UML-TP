import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Etudiant e1 = new Etudiant("E001", "Rakoto", "GLBD");
        Etudiant e2 = new Etudiant("E002", "Rabe", "IAD");

        
        Cours java = new Cours("JAVA01", "Java", 3);
        java.ajouterParcours("GLBD");
        java.ajouterParcours("ARSB");
        java.ajouterParcours("IAD");

        Cours uml = new Cours("UML01", "UML", 2);
        uml.ajouterParcours("GLBD");
        uml.ajouterParcours("IAD");

        Cours bdd = new Cours("BDD01", "BDD", 2);
        bdd.ajouterParcours("GLBD");
        bdd.ajouterParcours("ARSB");
        bdd.ajouterParcours("IAD");


        List<Inscription> registre = new ArrayList<>();


        Inscription i1 = new Inscription(e1, java, "2026-2027");
        i1.valider();
        i1.ajouterNote(new Note(14));
        registre.add(i1);
        e1.ajouterInscription(i1);

        Inscription i2 = new Inscription(e1, uml, "2026-2027");
        i2.valider();
        registre.add(i2);
        e1.ajouterInscription(i2);

        Inscription i3 = new Inscription(e2, bdd, "2026-2027");
        i3.valider();
        i3.ajouterNote(new Note(17));
        registre.add(i3);
        e2.ajouterInscription(i3);



        for (int i = 0; i < registre.size(); i++) {
            System.out.println(registre.get(i));
        }


        Cours reseau = new Cours("RES01", "Reseaux", 2);
        reseau.ajouterParcours("ARSB");


        try {
            Inscription horsParcours = new Inscription(e1, reseau, "2026-2027");
            horsParcours.valider();
        } catch (IllegalStateException e) {
            System.out.println("Refuse : " + e.getMessage());
        }


        try {
            Inscription doublon = new Inscription(e1, java, "2026-2027");
            doublon.valider();

            for (int i = 0; i < registre.size(); i++) {
                Inscription ancienne = registre.get(i);

                if (ancienne.getEtudiant().getMatricule().equals(e1.getMatricule())
                        && ancienne.getCours().getCode().equals(java.getCode())
                        && ancienne.getAnneeUniversitaire().equals("2026-2027")) {
                    throw new IllegalArgumentException("Inscription deja existante.");
                }
            }

            registre.add(doublon);

        } catch (IllegalArgumentException e) {
            System.out.println("Refuse : " + e.getMessage());
        }


        
        i2.annuler();
        System.out.println(i2);
    }
}
