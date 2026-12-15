import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestionAcademique gestion = new GestionAcademique();
        RapportService rapport = new RapportService();
        Scanner sc = new Scanner(System.in);

        boolean run = true;
        while (run) {
            afficherMenu();
            System.out.print("Choix : ");
            String choix = sc.nextLine();
            try {
                run = traiterChoix(choix, gestion, rapport, sc);
            } catch (Exception e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
        sc.close();
    }

    static void afficherMenu() {
        System.out.println("\n=== GESTION ACADEMIQUE ===");
        System.out.println("1. Ajouter un etudiant");
        System.out.println("2. Ajouter un enseignant");
        System.out.println("3. Creer un departement");
        System.out.println("4. Affecter un enseignant a un departement");
        System.out.println("5. Creer un parcours");
        System.out.println("6. Creer un cours");
        System.out.println("7. Ajouter un cours a un parcours");
        System.out.println("8. Inscrire un etudiant a un cours");
        System.out.println("9. Creer une evaluation");
        System.out.println("10. Saisir une note");
        System.out.println("11. Modifier une note");
        System.out.println("12. Afficher les etudiants");
        System.out.println("13. Afficher les enseignants");
        System.out.println("14. Afficher les cours");
        System.out.println("15. Generer un releve de notes");
        System.out.println("16. Afficher les etudiants admis");
        System.out.println("17. Rechercher un etudiant");
        System.out.println("0. Quitter");
    }

    static boolean traiterChoix(String c, GestionAcademique g, RapportService r, Scanner sc) {
        switch (c) {
            case "1":
                System.out.print("ID: "); String id = sc.nextLine();
                System.out.print("Nom: "); String nom = sc.nextLine();
                System.out.print("Prenom: "); String pre = sc.nextLine();
                System.out.print("Matricule: "); String mat = sc.nextLine();
                System.out.print("Niveau: "); String niv = sc.nextLine();
                System.out.print("Parcours: "); String par = sc.nextLine();
                g.ajouterEtudiant(new Etudiant(id, nom, pre, mat, niv, par));
                System.out.println("Etudiant ajoute.");
                break;
            case "2":
                System.out.print("ID: "); id = sc.nextLine();
                System.out.print("Nom: "); nom = sc.nextLine();
                System.out.print("Prenom: "); pre = sc.nextLine();
                System.out.print("Specialite: "); String spec = sc.nextLine();
                System.out.print("Grade: "); String grade = sc.nextLine();
                g.ajouterEnseignant(new Enseignant(id, nom, pre, spec, grade));
                System.out.println("Enseignant ajoute.");
                break;
            case "3":
                System.out.print("Nom departement: "); String dnom = sc.nextLine();
                g.ajouterDepartement(new Departement(dnom));
                System.out.println("Departement cree.");
                break;
            case "4":
                System.out.print("Nom departement: "); dnom = sc.nextLine();
                System.out.print("ID enseignant: "); String eid = sc.nextLine();
                Departement dep = trouverDepartement(g, dnom);
                Enseignant ens = trouverEnseignant(g, eid);
                if (dep != null && ens != null) {
                    dep.ajouterEnseignant(ens);
                    System.out.println("Enseignant affecte.");
                } else {
                    System.out.println("Departement ou enseignant introuvable.");
                }
                break;
            case "5":
                System.out.print("Nom parcours: "); String pnom = sc.nextLine();
                g.ajouterParcours(new Parcours(pnom));
                System.out.println("Parcours cree.");
                break;
            case "6":
                System.out.print("Code cours: "); String ccode = sc.nextLine();
                System.out.print("Intitule: "); String cint = sc.nextLine();
                System.out.print("Coefficient: "); int coef = Integer.parseInt(sc.nextLine());
                System.out.print("ID enseignant: "); eid = sc.nextLine();
                ens = trouverEnseignant(g, eid);
                if (ens != null) {
                    g.ajouterCours(new Cours(ccode, cint, coef, ens));
                    System.out.println("Cours cree.");
                } else {
                    System.out.println("Enseignant introuvable.");
                }
                break;
            case "7":
                System.out.print("Nom parcours: "); pnom = sc.nextLine();
                System.out.print("Code cours: "); ccode = sc.nextLine();
                Parcours p = trouverParcours(g, pnom);
                Cours cour = trouverCours(g, ccode);
                if (p != null && cour != null) {
                    p.ajouterCours(cour);
                    cour.ajouterParcours(p);
                    System.out.println("Cours ajoute au parcours.");
                } else {
                    System.out.println("Parcours ou cours introuvable.");
                }
                break;
            case "8":
                System.out.print("Matricule etudiant: "); mat = sc.nextLine();
                System.out.print("Code cours: "); ccode = sc.nextLine();
                System.out.print("Annee universitaire: "); String annee = sc.nextLine();
                Etudiant et = g.rechercherEtudiant(mat);
                cour = trouverCours(g, ccode);
                if (et != null && cour != null) {
                    Inscription insc = new Inscription(et, cour, annee);
                    g.ajouterInscription(insc);
                    System.out.println("Inscription enregistree.");
                } else {
                    System.out.println("Etudiant ou cours introuvable.");
                }
                break;
            case "9":
                System.out.print("Code cours: "); ccode = sc.nextLine();
                cour = trouverCours(g, ccode);
                if (cour != null) {
                    System.out.print("Code evaluation: "); String ecol = sc.nextLine();
                    System.out.print("Type: "); String type = sc.nextLine();
                    System.out.print("Coefficient: "); int ccoef = Integer.parseInt(sc.nextLine());
                    cour.ajouterEvaluation(new Evaluation(ecol, type, ccoef));
                    System.out.println("Evaluation creee.");
                } else {
                    System.out.println("Cours introuvable.");
                }
                break;
            case "10":
                System.out.print("Matricule etudiant: "); mat = sc.nextLine();
                System.out.print("Code cours: "); ccode = sc.nextLine();
                System.out.print("Code evaluation: "); String ecol = sc.nextLine();
                System.out.print("Valeur: "); double val = Double.parseDouble(sc.nextLine());
                et = g.rechercherEtudiant(mat);
                cour = trouverCours(g, ccode);
                if (et != null && cour != null) {
                    Evaluation ev = null;
                    for (Evaluation e : cour.getEvaluations()) {
                        if (e.getCode().equals(ecol)) { ev = e; break; }
                    }
                    if (ev != null) {
                        for (Inscription i : g.getInscriptions()) {
                            if (i.getEtudiant().getMatricule().equals(mat)
                                    && i.getCours().getCode().equals(ccode)) {
                                i.ajouterNote(ev, val);
                                System.out.println("Note saisie.");
                                break;
                            }
                        }
                    } else {
                        System.out.println("Evaluation introuvable.");
                    }
                } else {
                    System.out.println("Etudiant ou cours introuvable.");
                }
                break;
            case "11":
                System.out.print("Matricule etudiant: "); mat = sc.nextLine();
                System.out.print("Code cours: "); ccode = sc.nextLine();
                System.out.print("Code evaluation: "); ecol = sc.nextLine();
                System.out.print("Nouvelle valeur: "); val = Double.parseDouble(sc.nextLine());
                et = g.rechercherEtudiant(mat);
                cour = trouverCours(g, ccode);
                if (et != null && cour != null) {
                    Evaluation ev = null;
                    for (Evaluation e : cour.getEvaluations()) {
                        if (e.getCode().equals(ecol)) { ev = e; break; }
                    }
                    if (ev != null) {
                        for (Inscription i : g.getInscriptions()) {
                            if (i.getEtudiant().getMatricule().equals(mat)
                                    && i.getCours().getCode().equals(ccode)) {
                                i.ajouterNote(ev, val);
                                System.out.println("Note modifiee.");
                                break;
                            }
                        }
                    } else {
                        System.out.println("Evaluation introuvable.");
                    }
                } else {
                    System.out.println("Etudiant ou cours introuvable.");
                }
                break;
            case "12":
                for (Etudiant e : g.getEtudiants()) e.afficher();
                break;
            case "13":
                for (Enseignant e : g.getEnseignants()) e.afficher();
                break;
            case "14":
                for (Cours cr : g.getCours()) {
                    System.out.println(cr.getCode() + " - " + cr.getIntitule()
                            + " | coef=" + cr.getCoefficient()
                            + " | ens=" + (cr.getEnseignant() != null ? cr.getEnseignant().getNom() : "?"));
                }
                break;
            case "15":
                System.out.print("Matricule etudiant: "); mat = sc.nextLine();
                et = g.rechercherEtudiant(mat);
                if (et != null) {
                    ReleveNotes releve = new ReleveNotes(et, "2026-2027");
                    for (Inscription i : g.getInscriptions()) {
                        if (i.getEtudiant().getMatricule().equals(mat)) {
                            releve.ajouterInscription(i);
                        }
                    }
                    r.imprimer(releve);
                } else {
                    System.out.println("Etudiant introuvable.");
                }
                break;
            case "16":
                for (Etudiant e : g.getEtudiants()) {
                    ReleveNotes releve = new ReleveNotes(e, "2026-2027");
                    for (Inscription i : g.getInscriptions()) {
                        if (i.getEtudiant().getMatricule().equals(e.getMatricule())) {
                            releve.ajouterInscription(i);
                        }
                    }
                    try {
                        if (releve.estAdmis()) {
                            System.out.println(e.getMatricule() + " " + e.getNom() + " ADMIS (moy=" + releve.calculerMoyenne() + ")");
                        }
                    } catch (IllegalStateException ignored) {}
                }
                break;
            case "17":
                System.out.print("Matricule: "); mat = sc.nextLine();
                et = g.rechercherEtudiant(mat);
                if (et != null) et.afficher(); else System.out.println("Introuvable.");
                break;
            case "0":
                System.out.println("Au revoir !");
                return false;
            default:
                System.out.println("Choix invalide.");
        }
        return true;
    }

    static Departement trouverDepartement(GestionAcademique g, String nom) {
        for (Departement d : g.getDepartements()) if (d.getNom().equals(nom)) return d;
        return null;
    }

    static Enseignant trouverEnseignant(GestionAcademique g, String id) {
        for (Enseignant e : g.getEnseignants()) if (e.getIdentifiant().equals(id)) return e;
        return null;
    }

    static Parcours trouverParcours(GestionAcademique g, String nom) {
        for (Parcours p : g.getParcours()) if (p.getNom().equals(nom)) return p;
        return null;
    }

    static Cours trouverCours(GestionAcademique g, String code) {
        for (Cours c : g.getCours()) if (c.getCode().equals(code)) return c;
        return null;
    }
}
