public class Main {
    public static void main(String[] args) {
        Cours java = new Cours("JAVA01", "Java");
        java.ajouterEvaluation(new Evaluation("TP", "TP", 1));
        java.ajouterEvaluation(new Evaluation("EXAM", "Examen", 2));

        Cours uml = new Cours("UML01", "UML");
        uml.ajouterEvaluation(new Evaluation("TP", "TP", 1));
        uml.ajouterEvaluation(new Evaluation("EXAM", "Examen", 2));

        Inscription iJava = new Inscription("Rakoto", java);
        iJava.ajouterNote(java.getListeEvaluations().get(0), 14);
        iJava.ajouterNote(java.getListeEvaluations().get(1), 15);

        Inscription iUml = new Inscription("Rakoto", uml);
        iUml.ajouterNote(uml.getListeEvaluations().get(0), 15);

        ReleveNotes releve = new ReleveNotes("Rakoto", "2026-2027");
        releve.ajouterInscription(iJava);
        releve.ajouterInscription(iUml);

        afficher(iJava);
        System.out.println();
        afficher(releve);
        System.out.println();
        System.out.println("Releve admis ? " + releve.estAdmis());
        System.out.println("Moyenne releve : " + releve.calculerMoyenne());

        Inscription incomplet = new Inscription("Rabe", java);
        incomplet.ajouterNote(java.getListeEvaluations().get(0), 8);
        System.out.println();
        System.out.println("Incomplet admis ? " + incomplet.estAdmis());
        afficher(incomplet);
    }

    static void afficher(Evaluable e) {
        try {
            System.out.println("Moyenne : " + e.calculerMoyenne()
                    + " | Admis : " + e.estAdmis());
        } catch (IllegalStateException ex) {
            System.out.println("Incomplet : " + ex.getMessage());
        }
    }
}
