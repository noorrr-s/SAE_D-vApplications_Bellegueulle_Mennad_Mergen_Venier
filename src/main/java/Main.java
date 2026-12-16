import Modele.*;

public class Main {
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Donner le nom d'une classe.");
            return;
        }
        try {
            Class<?> classeJava = Class.forName(args[0]);
            Introspection introspection = new Introspection();
            ClasseModele resultat = introspection.analyserClasse(classeJava);

            System.out.println("Analyse de la classe : " + args[0]);

            System.out.println("\n--- Constructeur ---");
            for (int i = 0; i < resultat.getConstructeurs().size(); i++) {
                System.out.println(resultat.getConstructeurs().get(i));
            }

            System.out.println("\n--- Attributs ---");
            for (int i = 0; i < resultat.getAttributs().size(); i++) {
                System.out.println(resultat.getAttributs().get(i));
            }

            System.out.println("\n--- Méthodes ---");
            for (int i = 0; i < resultat.getMethodes().size(); i++) {
                System.out.println(resultat.getMethodes().get(i));
            }

        } catch (ClassNotFoundException e) {
            System.out.println("Classe introuvable : " + args[0]);
        }
    }
}
