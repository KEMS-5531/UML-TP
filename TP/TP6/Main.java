import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Etudiant etudiant1 = new Etudiant("E001", "Rakoto", "GLBD");
        Etudiant etudiant2 = new Etudiant("E002", "Rabe", "IAD");

        Cours java = new Cours("JAVA01", "Programmation Java", "GLBD");
        Cours uml = new Cours("UML01", "Conception UML", "GLBD");
        Cours bdd = new Cours("BDD01", "Bases de donnees", "IAD");

        List<Inscription> registre = new ArrayList<>();

        Inscription insc1 = new Inscription(etudiant1, java, "2026-2027");
        insc1.valider();
        insc1.ajouterNote(new Note(14));
        ajouterInscription(registre, insc1);

        Inscription insc2 = new Inscription(etudiant1, uml, "2026-2027");
        insc2.valider();
        ajouterInscription(registre, insc2);

        Inscription insc3 = new Inscription(etudiant2, bdd, "2026-2027");
        insc3.valider();
        insc3.ajouterNote(new Note(17));
        ajouterInscription(registre, insc3);

        for (Inscription i : registre) {
            System.out.println(i + " | Notes : " + i.getListeNotes());
        }

        try {
            Inscription insc4 = new Inscription(etudiant1, bdd, "2026-2027");
            insc4.valider();
            ajouterInscription(registre, insc4);
        } catch (IllegalStateException e) {
            System.out.println("Refuse : " + e.getMessage());
        }

        insc1.annuler();
        System.out.println();
        System.out.println("Apres annulation : " + insc1);
    }

    static void ajouterInscription(List<Inscription> registre, Inscription insc) {
        for (Inscription i : registre) {
            if (i.getEtudiant().getMatricule().equals(insc.getEtudiant().getMatricule())
                    && i.getCours().getCode().equals(insc.getCours().getCode())
                    && i.getAnneeUniversitaire().equals(insc.getAnneeUniversitaire())) {
                throw new IllegalArgumentException("Doublon : inscription deja existante pour cette annee.");
            }
        }
        registre.add(insc);
    }
}
