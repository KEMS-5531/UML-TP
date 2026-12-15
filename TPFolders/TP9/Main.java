import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestionAcademique gestion = new GestionAcademique();
        RapportService rapport = new RapportService();
        Scanner scanner = new Scanner(System.in);
        boolean continuer = true;

        while (continuer) {
            System.out.println();
            System.out.println("./GESTION ACADEMIQUE :");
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
            System.out.print("Choix : ");

            try {
                int choix = Integer.parseInt(scanner.nextLine());
                switch (choix) {
                    case 1: {
                        System.out.print("ID : ");
                        String id = scanner.nextLine();
                        System.out.print("Nom : ");
                        String nom = scanner.nextLine();
                        System.out.print("Prenom : ");
                        String prenom = scanner.nextLine();
                        System.out.print("Email : ");
                        String email = scanner.nextLine();
                        System.out.print("Telephone : ");
                        String telephone = scanner.nextLine();
                        System.out.print("Matricule : ");
                        String matricule = scanner.nextLine();
                        System.out.print("Niveau : ");
                        String niveau = scanner.nextLine();
                        System.out.print("Nom du parcours : ");
                        String nomParcours = scanner.nextLine();

                        Parcours parcours = gestion.rechercherParcours(nomParcours);
                        if (parcours == null) {
                            System.out.println("Erreur : parcours introuvable.");
                        } else {
                            Etudiant etudiant = new Etudiant(id, nom, prenom, email,
                                    telephone, matricule, niveau, parcours);
                            gestion.ajouterEtudiant(etudiant);
                            System.out.println("Etudiant ajoute.");
                        }
                        break;
                    }
                    case 2: {
                        System.out.print("ID : ");
                        String id = scanner.nextLine();
                        System.out.print("Nom : ");
                        String nom = scanner.nextLine();
                        System.out.print("Prenom : ");
                        String prenom = scanner.nextLine();
                        System.out.print("Email : ");
                        String email = scanner.nextLine();
                        System.out.print("Telephone : ");
                        String telephone = scanner.nextLine();
                        System.out.print("Specialite : ");
                        String specialite = scanner.nextLine();
                        System.out.print("Grade : ");
                        String grade = scanner.nextLine();

                        Enseignant enseignant = new Enseignant(id, nom, prenom, email,
                                telephone, specialite, grade);
                        gestion.ajouterEnseignant(enseignant);
                        System.out.println("Enseignant ajoute.");
                        break;
                    }
                    case 3: {
                        System.out.print("Nom du departement : ");
                        String nom = scanner.nextLine();
                        gestion.ajouterDepartement(new Departement(nom));
                        System.out.println("Departement cree.");
                        break;
                    }
                    case 4: {
                        System.out.print("Nom du departement : ");
                        String nom = scanner.nextLine();
                        System.out.print("Identifiant de l'enseignant : ");
                        String id = scanner.nextLine();
                        gestion.affecterEnseignantADepartement(nom, id);
                        System.out.println("Enseignant affecte.");
                        break;
                    }
                    case 5: {
                        System.out.print("Nom du parcours : ");
                        String nom = scanner.nextLine();
                        gestion.ajouterParcours(new Parcours(nom));
                        System.out.println("Parcours cree.");
                        break;
                    }
                    case 6: {
                        System.out.print("Code du cours : ");
                        String code = scanner.nextLine();
                        System.out.print("Intitule : ");
                        String intitule = scanner.nextLine();
                        System.out.print("Coefficient : ");
                        int coefficient = Integer.parseInt(scanner.nextLine());
                        System.out.print("Identifiant de l'enseignant : ");
                        String id = scanner.nextLine();

                        Enseignant enseignant = gestion.rechercherEnseignant(id);
                        if (enseignant == null) {
                            System.out.println("Erreur : enseignant introuvable.");
                        } else {
                            Cours cours = new Cours(code, intitule, coefficient, enseignant);
                            gestion.ajouterCours(cours);
                            System.out.println("Cours cree.");
                        }
                        break;
                    }
                    case 7: {
                        System.out.print("Nom du parcours : ");
                        String nom = scanner.nextLine();
                        System.out.print("Code du cours : ");
                        String code = scanner.nextLine();
                        gestion.ajouterCoursAParcours(nom, code);
                        System.out.println("Cours ajoute au parcours.");
                        break;
                    }
                    case 8: {
                        System.out.print("Matricule de l'etudiant : ");
                        String matricule = scanner.nextLine();
                        System.out.print("Code du cours : ");
                        String code = scanner.nextLine();
                        System.out.print("Annee universitaire : ");
                        String annee = scanner.nextLine();
                        gestion.inscrire(matricule, code, annee);
                        System.out.println("Inscription effectuee.");
                        break;
                    }
                    case 9: {
                        System.out.print("Code du cours : ");
                        String codeCours = scanner.nextLine();
                        System.out.print("Code de l'evaluation : ");
                        String code = scanner.nextLine();
                        System.out.print("Type : ");
                        String type = scanner.nextLine();
                        System.out.print("Coefficient : ");
                        int coefficient = Integer.parseInt(scanner.nextLine());
                        gestion.creerEvaluation(codeCours, code, type, coefficient);
                        System.out.println("Evaluation creee.");
                        break;
                    }
                    case 10:
                    case 11: {
                        System.out.print("Matricule de l'etudiant : ");
                        String matricule = scanner.nextLine();
                        System.out.print("Code du cours : ");
                        String codeCours = scanner.nextLine();
                        System.out.print("Annee universitaire : ");
                        String annee = scanner.nextLine();
                        System.out.print("Code de l'evaluation : ");
                        String codeEvaluation = scanner.nextLine();
                        System.out.print("Valeur de la note : ");
                        double valeur = Double.parseDouble(
                                scanner.nextLine().replace(',', '.'));

                        if (choix == 10) {
                            gestion.saisirNote(matricule, codeCours, annee,
                                    codeEvaluation, valeur);
                            System.out.println("Note saisie.");
                        } else {
                            gestion.modifierNote(matricule, codeCours, annee,
                                    codeEvaluation, valeur);
                            System.out.println("Note modifiee.");
                        }
                        break;
                    }
                    case 12: {
                        List<Etudiant> etudiants = gestion.getEtudiants();
                        if (etudiants.isEmpty()) {
                            System.out.println("Aucun etudiant.");
                        } else {
                            for (int i = 0; i < etudiants.size(); i++) {
                                etudiants.get(i).afficher();
                            }
                        }
                        break;
                    }
                    case 13: {
                        List<Enseignant> enseignants = gestion.getEnseignants();
                        if (enseignants.isEmpty()) {
                            System.out.println("Aucun enseignant.");
                        } else {
                            for (int i = 0; i < enseignants.size(); i++) {
                                enseignants.get(i).afficher();
                            }
                        }
                        break;
                    }
                    case 14: {
                        List<Cours> listeCours = gestion.getCours();
                        if (listeCours.isEmpty()) {
                            System.out.println("Aucun cours.");
                        } else {
                            for (int i = 0; i < listeCours.size(); i++) {
                                listeCours.get(i).afficherCours();
                            }
                        }
                        break;
                    }
                    case 15: {
                        System.out.print("Matricule de l'etudiant : ");
                        String matricule = scanner.nextLine();
                        System.out.print("Annee universitaire : ");
                        String annee = scanner.nextLine();
                        ReleveNotes releve = gestion.genererReleve(matricule, annee);
                        rapport.imprimer(releve);
                        break;
                    }
                    case 16: {
                        System.out.print("Annee universitaire : ");
                        String annee = scanner.nextLine();
                        List<Etudiant> admis = gestion.etudiantsAdmis(annee);
                        if (admis.isEmpty()) {
                            System.out.println("Aucun etudiant admis.");
                        } else {
                            for (int i = 0; i < admis.size(); i++) {
                                System.out.println(admis.get(i).getMatricule()
                                        + " - " + admis.get(i).getNom());
                            }
                        }
                        break;
                    }
                    case 17: {
                        System.out.print("Matricule de l'etudiant : ");
                        String matricule = scanner.nextLine();
                        Etudiant etudiant = gestion.rechercherEtudiant(matricule);
                        if (etudiant == null) {
                            System.out.println("Etudiant introuvable.");
                        } else {
                            etudiant.afficher();
                        }
                        break;
                    }
                    case 0:
                        System.out.println("Au revoir.");
                        continuer = false;
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (Exception e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
        scanner.close();
    }
}
