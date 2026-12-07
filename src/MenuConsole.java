import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class MenuConsole {

    private GestionnaireCourses gestionnaire;
    private Scanner scanner;

    public MenuConsole(GestionnaireCourses gestionnaire) {
        this.gestionnaire = gestionnaire;
        this.scanner = new Scanner(System.in);
    }

    public void lancer() {
        int choix = -1;
        try {
            while (choix != 0) {
                afficherMenu();
                choix = lireEntier("Votre choix : ");
                try {
                    switch (choix) {
                        case 1: ajouterVoiture(); break;
                        case 2: afficherVoitures(); break;
                        case 3: rechercherVoiture(); break;
                        case 4: modifierVoiture(); break;
                        case 5: supprimerVoiture(); break;
                        case 6: creerCourse(); break;
                        case 7: demarrerCourse(); break;
                        case 8: consulterResultats(); break;
                        case 0: System.out.println("Au revoir !"); break;
                        default: System.out.println("Erreur : choix invalide, saisissez un nombre entre 0 et 8.");
                    }
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Erreur : " + e.getMessage());
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("Fin de la saisie.");
        }
    }

    // Mode automatique : voitures et course prédéfinies, aucune saisie
    public void lancerModeAuto() {
        gestionnaire.ajouterVoiture(new Voiture("V1", "Ferrari", "Ferrari", 20));
        gestionnaire.ajouterVoiture(new Voiture("V2", "BMW", "BMW", 15));
        gestionnaire.ajouterVoiture(new Voiture("V3", "Renault", "Renault", 10));
        gestionnaire.creerCourse("C1", "Grand Prix", 100);
        gestionnaire.inscrireVoiture("V1");
        gestionnaire.inscrireVoiture("V2");
        gestionnaire.inscrireVoiture("V3");
        demarrerCourse();
    }

    private void afficherMenu() {
        System.out.println();
        System.out.println("=========================================");
        System.out.println("      GESTION DE COURSES AUTOMOBILES");
        System.out.println("=========================================");
        System.out.println("1. Ajouter une voiture");
        System.out.println("2. Afficher les voitures");
        System.out.println("3. Rechercher une voiture");
        System.out.println("4. Modifier une voiture");
        System.out.println("5. Supprimer une voiture");
        System.out.println("6. Créer et configurer une course");
        System.out.println("7. Démarrer une course");
        System.out.println("8. Consulter les résultats");
        System.out.println("0. Quitter");
        System.out.println("=========================================");
    }

    private void ajouterVoiture() {
        String id = lireTexte("Identifiant : ");
        if (gestionnaire.existe(id)) {
            throw new IllegalArgumentException("L'identifiant " + id + " est déjà utilisé.");
        }
        String nom = lireTexte("Nom : ");
        String marque = lireTexte("Marque : ");
        double vitesse = lireDouble("Vitesse (km/tour) : ");
        gestionnaire.ajouterVoiture(new Voiture(id, nom, marque, vitesse));
        System.out.println("Voiture ajoutée.");
    }

    private void afficherVoitures() {
        if (gestionnaire.getVoitures().isEmpty()) {
            System.out.println("Aucune voiture enregistrée.");
        }
        for (Voiture v : gestionnaire.getVoitures()) {
            System.out.println(v);
        }
    }

    private void rechercherVoiture() {
        String id = lireTexte("Identifiant : ");
        System.out.println(gestionnaire.rechercherVoiture(id));
    }

    private void modifierVoiture() {
        String id = lireTexte("Identifiant de la voiture à modifier : ");
        gestionnaire.rechercherVoiture(id);
        String nom = lireTexte("Nouveau nom : ");
        String marque = lireTexte("Nouvelle marque : ");
        double vitesse = lireDouble("Nouvelle vitesse (km/tour) : ");
        gestionnaire.modifierVoiture(id, nom, marque, vitesse);
        System.out.println("Voiture modifiée.");
    }

    private void supprimerVoiture() {
        String id = lireTexte("Identifiant de la voiture à supprimer : ");
        gestionnaire.supprimerVoiture(id);
        System.out.println("Voiture supprimée.");
    }

    private void creerCourse() {
        String id = lireTexte("Identifiant de la course : ");
        String nom = lireTexte("Nom de la course : ");
        double distance = lireDouble("Distance totale (km) : ");
        gestionnaire.creerCourse(id, nom, distance);
        System.out.println("Course créée.");
        afficherVoitures();
        String saisie = lireTexte("Identifiants des voitures participantes (séparés par des virgules) : ");
        for (String idVoiture : saisie.split(",")) {
            try {
                gestionnaire.inscrireVoiture(idVoiture.trim());
                System.out.println("Voiture " + idVoiture.trim() + " inscrite.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
        Course c = gestionnaire.getCourse();
        System.out.println("Course " + c.getId() + " - " + c.getNom() + " - " + c.getDistanceTotale() + " km");
        System.out.println("Participants : " + c.getParticipations().size());
        for (Participation p : c.getParticipations()) {
            System.out.println("  " + p.getVoiture());
        }
    }

    private void demarrerCourse() {
        gestionnaire.demarrerCourse();
        Course c = gestionnaire.getCourse();
        System.out.println("Départ de la course " + c.getNom() + " (" + c.getDistanceTotale() + " km)");
        while (!c.toutesArrivees()) {
            List<Participation> arrivees = c.jouerTour();
            System.out.println("--- Tour " + c.getNbToursTotal() + " ---");
            afficherProgression(c);
            for (Participation p : arrivees) {
                System.out.println(p.getVoiture().getNom() + " franchit la ligne d'arrivée !");
            }
        }
        afficherResultats(c);
    }

    private void consulterResultats() {
        Course c = gestionnaire.getCourse();
        if (c == null || !c.estTerminee()) {
            System.out.println("Aucun résultat disponible.");
            return;
        }
        afficherResultats(c);
    }

    private void afficherProgression(Course course) {
        for (Participation p : course.getParticipations()) {
            System.out.println("[" + p.getVoiture().getNom() + "] " + p.getDistanceParcourue()
                    + " / " + course.getDistanceTotale() + " km");
        }
    }

    private void afficherResultats(Course course) {
        System.out.println("============== CLASSEMENT ==============");
        int rang = 1;
        for (Participation p : course.getClassement()) {
            System.out.println(rang + ". " + p.getVoiture().getNom() + " - " + p.getDistanceParcourue()
                    + " km - " + p.getNbTours() + " tours");
            rang++;
        }
        System.out.println("Gagnant : " + course.getGagnant().getNom());
        System.out.println("Nombre total de tours : " + course.getNbToursTotal());
    }

    private int lireEntier(String message) {
        while (true) {
            String s = lireTexte(message);
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Erreur : veuillez saisir un nombre entier.");
            }
        }
    }

    private double lireDouble(String message) {
        while (true) {
            String s = lireTexte(message).replace(',', '.');
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("Erreur : veuillez saisir un nombre.");
            }
        }
    }

    private String lireTexte(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }
}
