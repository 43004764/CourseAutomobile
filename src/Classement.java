import java.util.ArrayList;
import java.util.List;

public class Classement {

    private List<Voiture> arrivees;

    public Classement() {
        this.arrivees = new ArrayList<>();
    }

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
