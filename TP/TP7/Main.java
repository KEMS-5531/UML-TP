public class Main {
    public static void main(String[] args) {
        Cours java = new Cours("JAVA01", "Programmation Java");
        java.ajouterEvaluation(new Evaluation("TP", "TP", 1));
        java.ajouterEvaluation(new Evaluation("EXAM", "Examen", 2));

        Inscription insc = new Inscription("Rakoto", java);
        insc.ajouterNote(java.getListeEvaluations().get(0), 16);
        insc.ajouterNote(java.getListeEvaluations().get(1), 13);

        System.out.println("Complete ? " + insc.estComplete());
        System.out.println("Moyenne : " + insc.calculerMoyenne());
        System.out.println("Attendu : 14.0 ( (16x1 + 13x2) / 3 )");

        insc.modifierNote(java.getListeEvaluations().get(0), 18);
        System.out.println("Nouvelle moyenne : " + insc.calculerMoyenne());

        try {
            insc.ajouterNote(java.getListeEvaluations().get(0), 15);
        } catch (IllegalArgumentException e) {
            System.out.println("Doublon refuse : " + e.getMessage());
        }

        try {
            insc.ajouterNote(new Evaluation("XX", "Autre", 1), 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Evaluation etrangere refusee : " + e.getMessage());
        }

        try {
            insc.ajouterNote(java.getListeEvaluations().get(0), 25);
        } catch (IllegalArgumentException e) {
            System.out.println("Note hors intervalle refusee : " + e.getMessage());
        }
    }
}
