import java.util.ArrayList;
import java.util.List;

public class Classement {

    private List<Voiture> arrivees;

    public Classement() {
        this.arrivees = new ArrayList<>();
    }

    // Enregistre une voiture à son arrivée ; renvoie sa position, ou -1 si elle est déjà enregistrée
    public synchronized int enregistrer(Voiture v) {
        if (arrivees.contains(v)) {
            return -1;
        }
        arrivees.add(v);
        return arrivees.size();
    }

    public synchronized List<Voiture> getArrivees() {
        return new ArrayList<>(arrivees);
    }
}
