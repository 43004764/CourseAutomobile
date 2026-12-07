public class Voiture {

    private String id;
    private String nom;
    private String marque;
    private double vitesse; // km par tour

    public Voiture(String id, String nom, String marque, double vitesse) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("L'identifiant est obligatoire.");
        }
        this.id = id.trim();
        setNom(nom);
        setMarque(marque);
        setVitesse(vitesse);
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getMarque() {
        return marque;
    }

    public double getVitesse() {
        return vitesse;
    }

    public void setNom(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom est obligatoire.");
        }
        this.nom = nom.trim();
    }

    public void setMarque(String marque) {
        if (marque == null || marque.trim().isEmpty()) {
            throw new IllegalArgumentException("La marque est obligatoire.");
        }
        this.marque = marque.trim();
    }

    public void setVitesse(double vitesse) {
        if (vitesse <= 0) {
            throw new IllegalArgumentException("La vitesse doit être supérieure à 0.");
        }
        this.vitesse = vitesse;
    }

    @Override
    public String toString() {
        return id + " - " + nom + " (" + marque + ") - " + vitesse + " km/tour";
    }
}
