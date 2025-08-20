import java.util.ArrayList;
import java.util.Scanner;

public class Application {
    private GestionTache gestion;
    private Scanner scanner = new Scanner(System.in);

    public Application(GestionTache gestion) {
        this.gestion = gestion;
    }

    public void start() {
        int choix;
        do {
            System.out.println("===== MENU =====");
            System.out.println("1. Ajouter une tâche");
            System.out.println("2. Lister les tâches");
            System.out.println("3. Terminer une tâche");
            System.out.println("4. Supprimer une tâche");
            System.out.println("5. Quitter");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();

            switch (choix) {
                case 1:
                    ajouter();
                    break;
                case 2:
                    gestion.afficherTache();
                    break;
                case 3:
                    terminer();
                    break;
                case 4:
                    supprimer();
                    break;
                case 5:
                    System.out.println("👋 Au revoir !");
                    break;
                default:
                    System.out.println("⚠️ Choix invalide !");
            }
        } while (choix != 5);
    }

    private void ajouter() {
        System.out.print("ID de la tâche : ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Titre : ");
        String titre = scanner.nextLine();
        System.out.print("Description : ");
        String description = scanner.nextLine();
        gestion.ajouterTache(new Tache(id, titre, description, false));
    }

    private void terminer() {
        System.out.print("ID de la tâche à terminer : ");
        int id = scanner.nextInt();
        gestion.terminerTache(id);
    }

    private void supprimer() {
        System.out.print("ID de la tâche à supprimer : ");
        int id = scanner.nextInt();
        gestion.supprimerTache(id);
    }
}
