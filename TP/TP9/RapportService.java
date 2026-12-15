public class RapportService {
    public void imprimer(ReleveNotes releve) {
        if (releve == null) {
            System.out.println("Releve nul.");
            return;
        }
        boolean vide = releve.getInscriptions().isEmpty();
        System.out.println("=== RELEVE DE NOTES ===");
        System.out.println("Etudiant : " + (vide ? "?" : releve.getInscriptions().get(0).getEtudiant().getNom()));
        System.out.println("Annee : " + (vide ? "?" : "2026-2027"));
        try {
            System.out.println("Moyenne : " + releve.calculerMoyenne());
            System.out.println("Decision : " + (releve.estAdmis() ? "Admis" : "Ajourne"));
        } catch (IllegalStateException e) {
            System.out.println("Releve incomplet.");
        }
    }
}
