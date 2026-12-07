import java.util.ArrayList;
import java.util.List;

public class GestionnaireCourses {

    private List<Voiture> voitures;
    private Course course;

    public GestionnaireCourses() {
        this.voitures = new ArrayList<>();
        this.course = null;
    }

    public void ajouterVoiture(Voiture v) {
        if (existe(v.getId())) {
            throw new IllegalArgumentException("L'identifiant " + v.getId() + " est déjà utilisé.");
        }
        voitures.add(v);
    }

    public boolean existe(String id) {
        for (Voiture v : voitures) {
            if (v.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    public Voiture rechercherVoiture(String id) {
        for (Voiture v : voitures) {
            if (v.getId().equals(id)) {
                return v;
            }
        }
        throw new IllegalArgumentException("Aucune voiture ne porte l'identifiant " + id + ".");
    }

    public List<Voiture> getVoitures() {
        return voitures;
    }

    public void modifierVoiture(String id, String nom, String marque, double vitesse) {
        Voiture v = rechercherVoiture(id);
        if (estEngagee(v)) {
            throw new IllegalStateException("La voiture " + id + " est inscrite à une course non terminée.");
        }
        if (vitesse <= 0) {
            throw new IllegalArgumentException("La vitesse doit être supérieure à 0.");
        }
        v.setNom(nom);
        v.setMarque(marque);
        v.setVitesse(vitesse);
    }

    public void supprimerVoiture(String id) {
        Voiture v = rechercherVoiture(id);
        if (estEngagee(v)) {
            throw new IllegalStateException("La voiture " + id + " est inscrite à une course non terminée.");
        }
        voitures.remove(v);
    }

    public void creerCourse(String id, String nom, double distance) {
        course = new Course(id, nom, distance); // remplace la course précédente
    }

    public void inscrireVoiture(String id) {
        if (course == null) {
            throw new IllegalStateException("Aucune course n'a été créée.");
        }
        course.inscrire(rechercherVoiture(id));
    }

    public void demarrerCourse() {
        if (course == null) {
            throw new IllegalStateException("Aucune course n'a été créée.");
        }
        course.demarrer();
    }

    public Course getCourse() {
        return course;
    }

    private boolean estEngagee(Voiture v) {
        return course != null && !course.estTerminee() && course.contient(v.getId());
    }
}
