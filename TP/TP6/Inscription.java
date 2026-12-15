import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Inscription {
    private final Etudiant etudiant;
    private final Cours cours;
    private final LocalDate dateInscription;
    private final String anneeUniversitaire;
    private String statut;
    private final List<Note> listeNotes = new ArrayList<>();

    public Inscription(Etudiant etudiant, Cours cours, String anneeUniversitaire) {
        if (etudiant == null || cours == null || anneeUniversitaire == null || anneeUniversitaire.isEmpty()) {
            throw new IllegalArgumentException("Tous les champs sont obligatoires.");
        }
        this.etudiant = etudiant;
        this.cours = cours;
        this.dateInscription = LocalDate.now();
        this.anneeUniversitaire = anneeUniversitaire;
        this.statut = "En cours";
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public Cours getCours() {
        return cours;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }

    public String getAnneeUniversitaire() {
        return anneeUniversitaire;
    }

    public String getStatut() {
        return statut;
    }

    public List<Note> getListeNotes() {
        return new ArrayList<>(listeNotes);
    }

    public void ajouterNote(Note note) {
        if (note != null) {
            listeNotes.add(note);
        }
    }

    public boolean valider() {
        if (!etudiant.getParcours().equals(cours.getParcours())) {
            throw new IllegalStateException("Inscription refusee : ce cours n'appartient pas au parcours de l'etudiant.");
        }
        statut = "Validee";
        return true;
    }

    public void annuler() {
        statut = "Annulee";
    }

    @Override
    public String toString() {
        return "Inscription[" + etudiant.getMatricule() + " -> " + cours.getCode()
                + " | " + anneeUniversitaire + " | " + statut + "]";
    }
}
