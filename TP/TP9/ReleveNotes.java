import java.util.ArrayList;
import java.util.List;

public class ReleveNotes {
    private Etudiant etudiant;
    private String annee;
    private final List<Inscription> inscriptions = new ArrayList<>();

    public ReleveNotes(Etudiant etudiant, String annee) {
        this.etudiant = etudiant;
        this.annee = annee;
    }

    public void ajouterInscription(Inscription i) {
        if (i != null) inscriptions.add(i);
    }

    public List<Inscription> getInscriptions() {
        return new ArrayList<>(inscriptions);
    }

    public double calculerMoyenne() {
        double moy = 0;
        int count = 0;
        for (Inscription i : inscriptions) {
            try { moy += i.calculerMoyenne(); count++; } catch (IllegalStateException ignored) {}
        }
        if (count == 0) throw new IllegalStateException("Aucune inscription complete.");
        return moy / count;
    }

    public boolean estAdmis() {
        try { return calculerMoyenne() >= 10; } catch (IllegalStateException e) { return false; }
    }
}
