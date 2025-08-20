import java.util.ArrayList;

public class GestionTache {
    ArrayList<Tache> taches;

    public GestionTache(ArrayList<Tache> taches) {
        this.taches = taches;
    }

    public void ajouterTache(Tache t) {
        taches.add(t);
    }

    public void afficherTache() {
        System.out.println(" ");
        for (Tache t : taches) {
            System.out.println(taches);
        }
        System.out.println(" ");
    }

    public void terminerTache(Integer id) {
        for (Tache t : taches) {
            if(t.id.equals(id)) {
                if(t.statut == true) {
                    System.out.println("La tâche " + t.id + " est déjà terminée");
                } else {
                    t.statut = true;
                    System.out.println("Tâche " + t.id + " terminée");
                }
            } else {
                System.out.println("Aucune tâche trouvée avec l'ID : " + id);
            }
        }
    }

    public void supprimerTache(Integer id) {
        for (int i=0;i<taches.size(); i++) {
            Tache currentTache = taches.get(i);
            if(currentTache.id.equals(id)) {
                taches.remove(i);
                System.out.println("Tâche " + id + " supprimée");
            } else {
                System.out.println("Aucune tâche trouvée avec l'ID : " + id);
            }
        }
    }
}
