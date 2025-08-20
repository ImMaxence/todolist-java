public class Tache {
    Integer id;
    String titre;
    String description;
    Boolean statut;

    public Tache(Integer id, String titre, String description, Boolean statut) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.statut = statut;
    }

    @Override
    public String toString() {
        return "tâche : " + id + " - " + titre + " - " + description + " - " + (statut ? "Terminée" : "En cours");
    }

}
