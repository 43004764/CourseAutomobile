public class VoitureRunnable implements Runnable {

    private static final int DELAI_MS = 500; // délai identique pour toutes les voitures

    private Participation participation;
    private double distanceTotale;
    private Classement classement;

    public VoitureRunnable(Participation participation, double distanceTotale, Classement classement) {
        this.participation = participation;
        this.distanceTotale = distanceTotale;
        this.classement = classement;
    }

    @Override
    public void run() {
        String nom = participation.getVoiture().getNom();
        while (!participation.estArrivee()) {
            participation.avancer(distanceTotale);
            System.out.println("[" + nom + "] " + participation.getDistanceParcourue()
                    + " / " + distanceTotale + " km");
            if (participation.estArrivee()) {
                int position = classement.enregistrer(participation.getVoiture());
                System.out.println(nom + " franchit la ligne d'arrivée ! (position " + position + ")");
            } else {
                try {
                    Thread.sleep(DELAI_MS);
                } catch (InterruptedException e) {
                    System.out.println(nom + " : thread interrompu.");
                    return;
                }
            }
        }
    }
}
