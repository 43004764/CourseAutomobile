import java.util.List;

// Tests automatisés de la version séquentielle (partie 1), sans JUnit.
// Code de sortie 0 si tous les tests réussissent, 1 sinon (le pipeline Jenkins échoue).
public class TestsCourse {

    private static int echecs = 0;

    public static void main(String[] args) {
        test("Creation d'une voiture", TestsCourse::testCreationVoiture);
        test("Progression d'une voiture", TestsCourse::testProgression);
        test("Detection de l'arrivee", TestsCourse::testDetectionArrivee);
        test("Validation des donnees", TestsCourse::testValidationDonnees);
        test("Coherence du classement", TestsCourse::testCoherenceClassement);
        System.out.println(echecs == 0 ? "TOUS LES TESTS ONT REUSSI" : echecs + " TEST(S) EN ECHEC");
        System.exit(echecs == 0 ? 0 : 1);
    }

    static void testCreationVoiture() {
        Voiture v = new Voiture("V1", "Ferrari", "Ferrari", 20);
        verifier(v.getId().equals("V1") && v.getNom().equals("Ferrari") && v.getVitesse() == 20,
                "les attributs de la voiture sont incorrects");
    }

    static void testProgression() {
        Participation p = new Participation(new Voiture("V1", "Ferrari", "Ferrari", 20));
        p.avancer(100);
        verifier(p.getDistanceParcourue() == 20 && p.getNbTours() == 1, "la voiture doit avoir parcouru 20 km en 1 tour");
    }

    static void testDetectionArrivee() {
        Participation p = new Participation(new Voiture("V1", "Ferrari", "Ferrari", 30));
        for (int i = 0; i < 4; i++) {
            p.avancer(100);
        }
        verifier(p.estArrivee() && p.getDistanceParcourue() == 100 && p.getNbTours() == 4,
                "la voiture doit etre arrivee en 4 tours, distance plafonnee a 100 km");
        p.avancer(100);
        verifier(p.getNbTours() == 4, "une voiture arrivee ne doit plus avancer");
    }

    static void testValidationDonnees() {
        verifierException(() -> new Voiture("V1", "Ferrari", "Ferrari", 0), "vitesse nulle acceptee");
        verifierException(() -> new Course("C1", "GP", -10), "distance negative acceptee");
        GestionnaireCourses g = new GestionnaireCourses();
        g.ajouterVoiture(new Voiture("V1", "Ferrari", "Ferrari", 20));
        verifierException(() -> g.ajouterVoiture(new Voiture("V1", "BMW", "BMW", 15)), "identifiant en double accepte");
    }

    static void testCoherenceClassement() {
        GestionnaireCourses g = new GestionnaireCourses();
        g.ajouterVoiture(new Voiture("V1", "Ferrari", "Ferrari", 20));
        g.ajouterVoiture(new Voiture("V2", "BMW", "BMW", 15));
        g.ajouterVoiture(new Voiture("V3", "Renault", "Renault", 10));
        g.creerCourse("C1", "Grand Prix", 100);
        g.inscrireVoiture("V3");
        g.inscrireVoiture("V2");
        g.inscrireVoiture("V1");
        g.demarrerCourse();
        Course c = g.getCourse();
        while (!c.toutesArrivees()) {
            c.jouerTour();
        }
        List<Participation> classement = c.getClassement();
        verifier(classement.get(0).getVoiture().getNom().equals("Ferrari")
                && classement.get(1).getVoiture().getNom().equals("BMW")
                && classement.get(2).getVoiture().getNom().equals("Renault"),
                "ordre attendu : Ferrari, BMW, Renault");
        verifier(c.getNbToursTotal() == 10, "nombre total de tours attendu : 10, obtenu : " + c.getNbToursTotal());
    }

    // ----- outils -----

    private static void test(String nom, Runnable corps) {
        try {
            corps.run();
            System.out.println("[OK]    " + nom);
        } catch (Throwable e) {
            echecs++;
            System.out.println("[ECHEC] " + nom + " : " + e.getMessage());
        }
    }

    private static void verifier(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void verifierException(Runnable action, String message) {
        try {
            action.run();
        } catch (IllegalArgumentException | IllegalStateException e) {
            return;
        }
        throw new AssertionError(message);
    }
}
