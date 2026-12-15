public class Main {
    public static void main(String[] args) {


        Cours java = new Cours("JAVA01", "Java", 3);
        Evaluation tp = java.ajouterEvaluation("TP", "TP", 1);
        Evaluation examen = java.ajouterEvaluation("EXAM", "Examen", 2);


        Inscription inscription = new Inscription("E001", java, "2026-2027");
        inscription.ajouterNote(tp, 16);
        inscription.ajouterNote(examen, 13);

        
        System.out.println("Complete : " + inscription.estComplete());
        System.out.println("Moyenne : " + inscription.calculerMoyenne());


        inscription.modifierNote(tp, 18);
        System.out.println("Nouvelle moyenne : " + inscription.calculerMoyenne());



        try {
            inscription.ajouterNote(tp, 15);
        } catch (IllegalArgumentException e) {
            System.out.println("Refuse : " + e.getMessage());
        }


        try {
            inscription.ajouterNote(new Evaluation("XX", "Autre", 1), 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Refuse : " + e.getMessage());
        }


        try {
            inscription.modifierNote(tp, 25);
        } catch (IllegalArgumentException e) {
            System.out.println("Refuse : " + e.getMessage());
        }


        try {
            inscription.modifierNote(tp, -1);
        } catch (IllegalArgumentException e) {
            System.out.println("Refuse : " + e.getMessage());
        }



        Cours uml = new Cours("UML01", "UML", 2);
        Evaluation tpUml = uml.ajouterEvaluation("TP", "TP", 1);
        uml.ajouterEvaluation("EXAM", "Examen", 2);
        Inscription incomplete = new Inscription("E002", uml, "2026-2027");
        incomplete.ajouterNote(tpUml, 12);


        
        System.out.println("Incomplete : " + incomplete.estComplete());
        try {
            incomplete.calculerMoyenne();
        } catch (IllegalStateException e) {
            System.out.println("Refuse : " + e.getMessage());
        }
    }
}
