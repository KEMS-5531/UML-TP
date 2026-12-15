import java.util.ArrayList;
import java.util.List;

public class GestionAcademique {
    private List<Etudiant> etudiants = new ArrayList<>();
    private List<Enseignant> enseignants = new ArrayList<>();
    private List<Departement> departements = new ArrayList<>();
    private List<Parcours> parcours = new ArrayList<>();
    private List<Cours> cours = new ArrayList<>();
    private List<Inscription> inscriptions = new ArrayList<>();

    public void ajouterEtudiant(Etudiant e) {
        if (e == null) {
            throw new IllegalArgumentException("Etudiant obligatoire.");
        }
        if (rechercherEtudiant(e.getMatricule()) != null) {
            throw new IllegalArgumentException("Matricule deja utilise.");
        }
        etudiants.add(e);
    }

    public Etudiant rechercherEtudiant(String matricule) {
        for (int i = 0; i < etudiants.size(); i++) {
            if (etudiants.get(i).getMatricule().equals(matricule)) {
                return etudiants.get(i);
            }
        }
        return null;
    }

    public void ajouterEnseignant(Enseignant e) {
        if (e == null) {
            throw new IllegalArgumentException("Enseignant obligatoire.");
        }
        if (rechercherEnseignant(e.getId()) != null) {
            throw new IllegalArgumentException("Enseignant deja existant.");
        }
        enseignants.add(e);
    }

    public Enseignant rechercherEnseignant(String id) {
        for (int i = 0; i < enseignants.size(); i++) {
            if (enseignants.get(i).getId().equals(id)) {
                return enseignants.get(i);
            }
        }
        return null;
    }

    public void ajouterDepartement(Departement d) {
        if (d == null) {
            throw new IllegalArgumentException("Departement obligatoire.");
        }
        if (rechercherDepartement(d.getNom()) != null) {
            throw new IllegalArgumentException("Departement deja existant.");
        }
        departements.add(d);
    }

    public Departement rechercherDepartement(String nom) {
        for (int i = 0; i < departements.size(); i++) {
            if (departements.get(i).getNom().equals(nom)) {
                return departements.get(i);
            }
        }
        return null;
    }

    public void ajouterParcours(Parcours p) {
        if (p == null) {
            throw new IllegalArgumentException("Parcours obligatoire.");
        }
        if (rechercherParcours(p.getNom()) != null) {
            throw new IllegalArgumentException("Parcours deja existant.");
        }
        parcours.add(p);
    }

    public Parcours rechercherParcours(String nom) {
        for (int i = 0; i < parcours.size(); i++) {
            if (parcours.get(i).getNom().equals(nom)) {
                return parcours.get(i);
            }
        }
        return null;
    }

    public void ajouterCours(Cours c) {
        if (c == null) {
            throw new IllegalArgumentException("Cours obligatoire.");
        }
        if (rechercherCours(c.getCode()) != null) {
            throw new IllegalArgumentException("Cours deja existant.");
        }
        cours.add(c);
    }

    public Cours rechercherCours(String code) {
        for (int i = 0; i < cours.size(); i++) {
            if (cours.get(i).getCode().equals(code)) {
                return cours.get(i);
            }
        }
        return null;
    }

    public void affecterEnseignantADepartement(String nomDepartement, String idEnseignant) {
        Departement departement = rechercherDepartement(nomDepartement);
        if (departement == null) {
            throw new IllegalArgumentException("Departement introuvable.");
        }
        Enseignant enseignant = rechercherEnseignant(idEnseignant);
        if (enseignant == null) {
            throw new IllegalArgumentException("Enseignant introuvable.");
        }
        departement.ajouterEnseignant(enseignant);
    }

    public void ajouterCoursAParcours(String nomParcours, String codeCours) {
        Parcours p = rechercherParcours(nomParcours);
        if (p == null) {
            throw new IllegalArgumentException("Parcours introuvable.");
        }
        Cours c = rechercherCours(codeCours);
        if (c == null) {
            throw new IllegalArgumentException("Cours introuvable.");
        }
        p.ajouterCours(c);
    }

    public Inscription rechercherInscription(String matricule, String codeCours, String annee) {
        for (int i = 0; i < inscriptions.size(); i++) {
            Inscription inscription = inscriptions.get(i);
            if (inscription.getEtudiant().getMatricule().equals(matricule)
                    && inscription.getCours().getCode().equals(codeCours)
                    && inscription.getAnneeUniversitaire().equals(annee)) {
                return inscription;
            }
        }
        return null;
    }

    public Inscription inscrire(String matricule, String codeCours, String annee) {
        Etudiant etudiant = rechercherEtudiant(matricule);
        if (etudiant == null) {
            throw new IllegalArgumentException("Etudiant introuvable.");
        }
        Cours coursTrouve = rechercherCours(codeCours);
        if (coursTrouve == null) {
            throw new IllegalArgumentException("Cours introuvable.");
        }
        if (rechercherInscription(matricule, codeCours, annee) != null) {
            throw new IllegalArgumentException("Inscription deja existante.");
        }
        Inscription inscription = new Inscription(etudiant, coursTrouve, annee);
        inscription.valider();
        inscriptions.add(inscription);
        etudiant.ajouterInscription(inscription);
        return inscription;
    }

    public void supprimerInscription(Inscription inscription) {
        if (inscription == null) {
            throw new IllegalArgumentException("Inscription obligatoire.");
        }
        inscription.supprimerNotes();
        inscription.getEtudiant().retirerInscription(inscription);
        inscriptions.remove(inscription);
    }

    public void creerEvaluation(String codeCours, String code, String type, int coefficient) {
        Cours c = rechercherCours(codeCours);
        if (c == null) {
            throw new IllegalArgumentException("Cours introuvable.");
        }
        c.ajouterEvaluation(code, type, coefficient);
    }

    public void saisirNote(String matricule, String codeCours, String annee,
                          String codeEvaluation, double valeur) {
        Inscription inscription = rechercherInscription(matricule, codeCours, annee);
        if (inscription == null) {
            throw new IllegalArgumentException("Inscription introuvable.");
        }
        Evaluation evaluation = inscription.getCours().getEvaluation(codeEvaluation);
        if (evaluation == null) {
            throw new IllegalArgumentException("Evaluation introuvable.");
        }
        inscription.ajouterNote(evaluation, valeur);
    }

    public void modifierNote(String matricule, String codeCours, String annee,
                             String codeEvaluation, double valeur) {
        Inscription inscription = rechercherInscription(matricule, codeCours, annee);
        if (inscription == null) {
            throw new IllegalArgumentException("Inscription introuvable.");
        }
        Evaluation evaluation = inscription.getCours().getEvaluation(codeEvaluation);
        if (evaluation == null) {
            throw new IllegalArgumentException("Evaluation introuvable.");
        }
        inscription.modifierNote(evaluation, valeur);
    }

    public ReleveNotes genererReleve(String matricule, String annee) {
        Etudiant etudiant = rechercherEtudiant(matricule);
        if (etudiant == null) {
            throw new IllegalArgumentException("Etudiant introuvable.");
        }
        ReleveNotes releve = new ReleveNotes(etudiant, annee);
        for (int i = 0; i < inscriptions.size(); i++) {
            Inscription inscription = inscriptions.get(i);
            if (inscription.getEtudiant().getMatricule().equals(matricule)
                    && inscription.getAnneeUniversitaire().equals(annee)
                    && !inscription.getStatut().equals("Annulee")) {
                releve.ajouterInscription(inscription);
            }
        }
        return releve;
    }

    public List<Etudiant> etudiantsAdmis(String annee) {
        List<Etudiant> admis = new ArrayList<>();
        for (int i = 0; i < etudiants.size(); i++) {
            Etudiant etudiant = etudiants.get(i);
            ReleveNotes releve = genererReleve(etudiant.getMatricule(), annee);
            if (releve.estAdmis()) {
                admis.add(etudiant);
            }
        }
        return admis;
    }

    public List<Etudiant> getEtudiants() {
        return new ArrayList<>(etudiants);
    }

    public List<Enseignant> getEnseignants() {
        return new ArrayList<>(enseignants);
    }

    public List<Cours> getCours() {
        return new ArrayList<>(cours);
    }
}
