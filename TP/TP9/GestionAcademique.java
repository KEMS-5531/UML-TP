import java.util.ArrayList;
import java.util.List;

public class GestionAcademique {
    private final List<Etudiant> etudiants = new ArrayList<>();
    private final List<Enseignant> enseignants = new ArrayList<>();
    private final List<Departement> departements = new ArrayList<>();
    private final List<Parcours> parcours = new ArrayList<>();
    private final List<Cours> cours = new ArrayList<>();
    private final List<Inscription> inscriptions = new ArrayList<>();

    public void ajouterEtudiant(Etudiant e) {
        if (e != null && !existeEtudiant(e.getMatricule())) etudiants.add(e);
    }

    public boolean existeEtudiant(String matricule) {
        for (Etudiant e : etudiants) if (e.getMatricule().equals(matricule)) return true;
        return false;
    }

    public void ajouterEnseignant(Enseignant e) {
        if (e != null) enseignants.add(e);
    }

    public void ajouterDepartement(Departement d) {
        if (d != null) departements.add(d);
    }

    public void ajouterParcours(Parcours p) {
        if (p != null) parcours.add(p);
    }

    public void ajouterCours(Cours c) {
        if (c != null) cours.add(c);
    }

    public void ajouterInscription(Inscription i) {
        if (i == null) return;
        for (Inscription exist : inscriptions) {
            if (exist.getEtudiant().getMatricule().equals(i.getEtudiant().getMatricule())
                    && exist.getCours().getCode().equals(i.getCours().getCode())
                    && exist.getAnneeUniversitaire().equals(i.getAnneeUniversitaire())) {
                return;
            }
        }
        inscriptions.add(i);
        i.getEtudiant().ajouterInscription(i);
    }

    public Etudiant rechercherEtudiant(String matricule) {
        for (Etudiant e : etudiants) if (e.getMatricule().equals(matricule)) return e;
        return null;
    }

    public Cours rechercherCours(String code) {
        for (Cours c : cours) if (c.getCode().equals(code)) return c;
        return null;
    }

    public List<Etudiant> getEtudiants() { return new ArrayList<>(etudiants); }
    public List<Enseignant> getEnseignants() { return new ArrayList<>(enseignants); }
    public List<Departement> getDepartements() { return new ArrayList<>(departements); }
    public List<Parcours> getParcours() { return new ArrayList<>(parcours); }
    public List<Cours> getCours() { return new ArrayList<>(cours); }
    public List<Inscription> getInscriptions() { return new ArrayList<>(inscriptions); }
}
