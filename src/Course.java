import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Course {

    private String id;
    private String nom;
    private double distanceTotale;
    private List<Participation> participations;
    private int nbToursTotal;
    private boolean demarree;

    public Course(String id, String nom, double distanceTotale) {
        if (id == null || id.trim().isEmpty() || nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("L'identifiant et le nom de la course sont obligatoires.");
        }
        if (distanceTotale <= 0) {
            throw new IllegalArgumentException("La distance de la course doit être supérieure à 0.");
        }
        this.id = id.trim();
        this.nom = nom.trim();
        this.distanceTotale = distanceTotale;
        this.participations = new ArrayList<>();
        this.nbToursTotal = 0;
        this.demarree = false;
    }

    public void inscrire(Voiture v) {
        if (demarree) {
            throw new IllegalStateException("La course a déjà été lancée.");
        }
        if (contient(v.getId())) {
            throw new IllegalArgumentException("La voiture " + v.getId() + " est déjà inscrite.");
        }
        participations.add(new Participation(v));
    }

    public boolean contient(String idVoiture) {
        for (Participation p : participations) {
            if (p.getVoiture().getId().equals(idVoiture)) {
                return true;
            }
        }
        return false;
    }

    public boolean estValide() {
        return !demarree && participations.size() >= 2;
    }

    public void demarrer() {
        if (!estValide()) {
            throw new IllegalStateException("Impossible de lancer la course : au moins 2 voitures sont nécessaires.");
        }
        demarree = true;
        nbToursTotal = 0;
    }

    public List<Participation> jouerTour() {
        List<Participation> arriveesDuTour = new ArrayList<>();
        nbToursTotal++;
        for (Participation p : participations) {
            if (!p.estArrivee()) {
                p.avancer(distanceTotale);
                if (p.estArrivee()) {
                    arriveesDuTour.add(p);
                }
            }
        }
        arriveesDuTour.sort(ordreClassement());
        return arriveesDuTour;
    }

    public boolean toutesArrivees() {
        for (Participation p : participations) {
            if (!p.estArrivee()) {
                return false;
            }
        }
        return true;
    }

    public boolean estTerminee() {
        return demarree && toutesArrivees();
    }

    // Classement : nombre de tours, puis temps théorique (distance / vitesse), puis identifiant
    public List<Participation> getClassement() {
        List<Participation> classement = new ArrayList<>(participations);
        classement.sort(ordreClassement());
        return classement;
    }

    public Voiture getGagnant() {
        return getClassement().get(0).getVoiture();
    }

    private Comparator<Participation> ordreClassement() {
        return Comparator.comparingInt(Participation::getNbTours)
                .thenComparingDouble(p -> p.tempsTheorique(distanceTotale))
                .thenComparing(p -> p.getVoiture().getId());
    }

    public List<Participation> getParticipations() {
        return participations;
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public double getDistanceTotale() {
        return distanceTotale;
    }

    public int getNbToursTotal() {
        return nbToursTotal;
    }
}
