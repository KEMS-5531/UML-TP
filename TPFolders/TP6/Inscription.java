import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Inscription {
    
    private Etudiant etudiant;
    private Cours cours;
    private LocalDate dateInscription;
    private String anneeUniversitaire;
    private String statut;
    private List<Note> notes = new ArrayList<>();
    

    public Inscription(Etudiant etudiant, Cours cours, String anneeUniversitaire) {

        if (etudiant == null || cours == null || anneeUniversitaire == null
                || anneeUniversitaire.isEmpty()) {
            throw new IllegalArgumentException("Champs obligatoires.");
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

    public List<Note> getNotes() {
        return new ArrayList<>(notes);
    }



    
    public void ajouterNote(Note note) {

        if (note == null) {
            throw new IllegalArgumentException("Note obligatoire.");
        }
        notes.add(note);
    }


    public boolean valider() {

        if (!cours.estDansParcours(etudiant.getParcours())) {
            throw new IllegalStateException("Cours hors parcours.");
        }

        statut = "Validee";
        return true;
    }



    public void annuler() {
        statut = "Annulee";
    }

    public String toString() {
        
        return etudiant.getMatricule() + " -> " + cours.getCode()
                + " | " + anneeUniversitaire + " | " + statut;
    }
}
