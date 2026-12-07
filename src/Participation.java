public class Participation {

    private Voiture voiture;
    private double distanceParcourue;
    private int nbTours;
    private boolean arrivee;

    public Participation(Voiture voiture) {
        this.voiture = voiture;
        this.distanceParcourue = 0;
        this.nbTours = 0;
        this.arrivee = false;
    }

    public void avancer(double distanceTotale) {
        if (arrivee) {
            return; // une voiture arrivée ne progresse plus
        }
        nbTours++;
        distanceParcourue = Math.min(distanceParcourue + voiture.getVitesse(), distanceTotale);
        if (distanceParcourue >= distanceTotale) {
            arrivee = true;
        }
    }

    public boolean estArrivee() {
        return arrivee;
    }

    public double tempsTheorique(double distanceTotale) {
        return distanceTotale / voiture.getVitesse();
    }

    public Voiture getVoiture() {
        return voiture;
    }

    public double getDistanceParcourue() {
        return distanceParcourue;
    }

    public int getNbTours() {
        return nbTours;
    }
}
