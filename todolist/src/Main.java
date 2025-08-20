import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Tache> taches = new ArrayList<>();
        GestionTache gestion = new GestionTache(taches);
        Application app = new Application(gestion);
        app.start();
    }
}