package tpcollection2;

import java.util.Scanner;

public class MainAnnuaire {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Annuaire annuaire = new Annuaire();
        String cmd;

        System.out.println("Commandes :");
        System.out.println("+nom  → ajouter une fiche");
        System.out.println("?nom  → chercher une fiche");
        System.out.println("!     → afficher tout");
        System.out.println(".     → quitter");

        while (true) {
            System.out.print("\n> ");
            cmd = sc.nextLine();

            if (cmd.equals(".")) {
                System.out.println("Fin du programme.");
                break;
            }

            if (cmd.startsWith("?")) {
                String nom = cmd.substring(1);
                Fiche f = annuaire.chercher(nom);

                if (f != null)
                    System.out.println(f);
                else
                    System.out.println("Introuvable");
            }

            else if (cmd.startsWith("+")) {
                String nom = cmd.substring(1);

                System.out.print("Numéro : ");
                String num = sc.nextLine();

                System.out.print("Adresse : ");
                String adr = sc.nextLine();

                annuaire.ajouter(new Fiche(nom, num, adr));
                System.out.println("Ajouté");
            }

            else if (cmd.equals("!")) {
                annuaire.afficherTout();
            }

            else {
                System.out.println("Commande inconnue");
            }
        }

        sc.close();
    }
}
