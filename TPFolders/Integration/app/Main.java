package app;

import java.util.ArrayList;
import model.Cours;
import model.Departement;
import model.Enseignant;
import model.Etudiant;
import model.Evaluation;
import model.Inscription;
import model.Parcours;
import model.ReleveNotes;
import service.GestionAcademique;
import service.RapportService;

public class Main {
    static double noteSelon(String matricule, String codeCours) {
        if (matricule.equals("E001")) {
            if (codeCours.equals("JAVA01")) {
                return 14;
            }
            if (codeCours.equals("UML01")) {
                return 15;
            }
            if (codeCours.equals("BDD01")) {
                return 12;
            }
        }
        if (matricule.equals("E002")) {
            if (codeCours.equals("JAVA01")) {
                return 16;
            }
            if (codeCours.equals("UML01")) {
                return 14;
            }
            if (codeCours.equals("BDD01")) {
                return 17;
            }
        }
        if (matricule.equals("E003")) {
            if (codeCours.equals("JAVA01")) {
                return 8;
            }
            if (codeCours.equals("BDD01")) {
                return 11;
            }
        }
        if (matricule.equals("E004")) {
            if (codeCours.equals("JAVA01")) {
                return 9;
            }
            if (codeCours.equals("UML01")) {
                return 8;
            }
            if (codeCours.equals("BDD01")) {
                return 10;
            }
        }
        if (matricule.equals("E005")) {
            if (codeCours.equals("JAVA01")) {
                return 18;
            }
            if (codeCours.equals("UML01")) {
                return 17;
            }
            if (codeCours.equals("BDD01")) {
                return 16;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        GestionAcademique g = new GestionAcademique();

        Parcours glbd = new Parcours("GLBD");
        Parcours arsb = new Parcours("ARSB");
        Parcours iad = new Parcours("IAD");
        g.ajouterParcours(glbd);
        g.ajouterParcours(arsb);
        g.ajouterParcours(iad);

        Enseignant ensJava = new Enseignant("ENS001", "Rakotomalala", "Jean", "rakoto@insi.mg",
                "0340000001", "Java", "Maitre de conferences");
        Enseignant ensBdd = new Enseignant("ENS002", "Randria", "Paul", "randria@insi.mg",
                "0340000002", "BDD", "Assistant");
        Enseignant ensUml = new Enseignant("ENS003", "Ramanantsoa", "Marie", "rama@insi.mg",
                "0340000003", "UML", "Professeur");
        g.ajouterEnseignant(ensJava);
        g.ajouterEnseignant(ensBdd);
        g.ajouterEnseignant(ensUml);

        Departement info = new Departement("Informatique");
        Departement ia = new Departement("IA");
        g.ajouterDepartement(info);
        g.ajouterDepartement(ia);
        info.ajouterEnseignant(ensJava);
        info.ajouterEnseignant(ensUml);
        ia.ajouterEnseignant(ensBdd);
        ia.ajouterEnseignant(ensUml);

        Cours java = new Cours("JAVA01", "Java", 3, ensJava);
        Cours uml = new Cours("UML01", "UML", 2, ensUml);
        Cours bdd = new Cours("BDD01", "BDD", 2, ensBdd);
        g.ajouterCours(java);
        g.ajouterCours(uml);
        g.ajouterCours(bdd);

        glbd.ajouterCours(java);
        glbd.ajouterCours(uml);
        glbd.ajouterCours(bdd);
        arsb.ajouterCours(java);
        arsb.ajouterCours(bdd);
        iad.ajouterCours(java);
        iad.ajouterCours(uml);
        iad.ajouterCours(bdd);

        Etudiant rakoto = new Etudiant("E001", "Rakoto", "Ando", glbd);
        Etudiant rabe = new Etudiant("E002", "Rabe", "Benoit", iad);
        Etudiant rasoa = new Etudiant("E003", "Rasoa", "Clara", arsb);
        Etudiant rado = new Etudiant("E004", "Rado", "David", glbd);
        Etudiant fara = new Etudiant("E005", "Fara", "Emma", iad);
        g.ajouterEtudiant(rakoto);
        g.ajouterEtudiant(rabe);
        g.ajouterEtudiant(rasoa);
        g.ajouterEtudiant(rado);
        g.ajouterEtudiant(fara);

        java.ajouterEvaluation("JAVA-TP", "TP", 1);
        java.ajouterEvaluation("JAVA-EX", "Examen", 2);
        uml.ajouterEvaluation("UML-TP", "TP", 1);
        uml.ajouterEvaluation("UML-EX", "Examen", 2);
        bdd.ajouterEvaluation("BDD-TP", "TP", 1);
        bdd.ajouterEvaluation("BDD-EX", "Examen", 2);

        ArrayList<Etudiant> etudiants = g.getEtudiants();
        for (Etudiant e : etudiants) {
            for (Cours c : e.getParcours().getCours()) {
                g.inscrire(e, c, "2026-2027");
            }
        }

        for (Etudiant e : etudiants) {
            for (Inscription i : e.getInscriptions()) {
                if (i.getAnneeUniversitaire().equals("2026-2027")) {
                    double valeur = noteSelon(e.getMatricule(), i.getCours().getCode());
                    for (Evaluation ev : i.getCours().getEvaluations()) {
                        i.ajouterNote(ev, valeur);
                    }
                }
            }
        }

        System.out.println();
        System.out.println("=== RELEVE RAKOTO ===");
        RapportService service = new RapportService();
        service.imprimer(new ReleveNotes(rakoto, "2026-2027"));

        System.out.println();
        System.out.println("=== RESULTATS ===");
        ArrayList<Etudiant> admis = new ArrayList<>();
        for (Etudiant e : etudiants) {
            ReleveNotes r = new ReleveNotes(e, "2026-2027");
            String decision = "AJOURNE";
            if (r.estAdmis()) {
                decision = "ADMIS";
                admis.add(e);
            }
            System.out.println(e.getMatricule() + " " + e.getNom() + " | "
                    + e.getParcours().getNom() + " | "
                    + String.format("%.2f", r.calculerMoyenne()).replace('.', ',')
                    + "/20 | " + decision);
        }
        System.out.println("Taux de reussite : " + (admis.size() * 100 / etudiants.size()) + "%");

        System.out.println();
        System.out.println("=== ETUDIANTS ADMIS ===");
        for (Etudiant e : admis) {
            System.out.println(" - " + e.getMatricule() + " " + e.getNom());
        }

        System.out.println();
        System.out.println("=== LISTES ===");
        for (Etudiant e : etudiants) {
            e.afficher();
        }
        for (Enseignant e : g.getEnseignants()) {
            e.afficher();
        }
        for (Cours c : g.getCours()) {
            c.afficherCours();
        }

        System.out.println();
        System.out.println("=== RECHERCHE E003 ===");
        Etudiant trouve = g.rechercherEtudiant("E003");
        if (trouve != null) {
            trouve.afficher();
        } else {
            System.out.println("Etudiant introuvable");
        }

        System.out.println();
        System.out.println("=== TEST SUPPRESSION INSCRIPTION ===");
        Inscription insIncomplete = g.inscrire(rado, java, "2025-2026");
        if (insIncomplete != null) {
            System.out.println("Complete avant notes : " + insIncomplete.estComplete());
            insIncomplete.ajouterNote(java.getEvaluations().get(0), 10);
            System.out.println("Notes avant suppression : " + insIncomplete.getNotes().size());
            g.supprimerInscription(insIncomplete);
            System.out.println("Inscription retiree du registre");
        }
    }
}
