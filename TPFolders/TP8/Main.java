public class Main {
    public static void main(String[] args) {


        Cours java = new Cours("JAVA01", "Java", 3);
        Evaluation tpJava = java.ajouterEvaluation("TP", "TP", 1);
        Evaluation examJava = java.ajouterEvaluation("EXAM", "Examen", 2);


        Cours uml = new Cours("UML01", "UML", 2);
        Evaluation tpUml = uml.ajouterEvaluation("TP", "TP", 1);
        Evaluation examUml = uml.ajouterEvaluation("EXAM", "Examen", 2);


        Cours bdd = new Cours("BDD01", "BDD", 2);
        Evaluation tpBdd = bdd.ajouterEvaluation("TP", "TP", 1);
        Evaluation examBdd = bdd.ajouterEvaluation("EXAM", "Examen", 2);


        Inscription iJava = new Inscription("E001", java, "2026-2027");
        iJava.ajouterNote(tpJava, 14);
        iJava.ajouterNote(examJava, 14);


        Inscription iUml = new Inscription("E001", uml, "2026-2027");
        iUml.ajouterNote(tpUml, 15);
        iUml.ajouterNote(examUml, 15);


        Inscription iBdd = new Inscription("E001", bdd, "2026-2027");
        iBdd.ajouterNote(tpBdd, 12);
        iBdd.ajouterNote(examBdd, 12);

        
        ReleveNotes releve = new ReleveNotes("E001", "2026-2027");
        releve.ajouterInscription(iJava);
        releve.ajouterInscription(iUml);
        releve.ajouterInscription(iBdd);


        Evaluable e1 = iJava;
        Evaluable e2 = releve;



        
        System.out.println("Moyenne inscription : " + e1.calculerMoyenne());
        System.out.println("Admis inscription : " + e1.estAdmis());
        System.out.println("Moyenne releve : " + e2.calculerMoyenne());
        System.out.println("Admis releve : " + e2.estAdmis());

        Inscription incomplete = new Inscription("E002", java, "2026-2027");
        incomplete.ajouterNote(tpJava, 16);

        System.out.println("Incomplet admis : " + incomplete.estAdmis());


        ReleveNotes releveIncomplet = new ReleveNotes("E002", "2026-2027");
        releveIncomplet.ajouterInscription(incomplete);


        
        System.out.println("Releve incomplet admis : " + releveIncomplet.estAdmis());
    }
}
