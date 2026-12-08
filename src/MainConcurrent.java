public class MainConcurrent {

    public static void main(String[] args) {
        GestionnaireCourses gestionnaire = new GestionnaireCourses();
        gestionnaire.ajouterVoiture(new Voiture("V1", "Ferrari", "Ferrari", 20));
        gestionnaire.ajouterVoiture(new Voiture("V2", "BMW", "BMW", 15));
        gestionnaire.ajouterVoiture(new Voiture("V3", "Renault", "Renault", 10));
        gestionnaire.creerCourse("C1", "Grand Prix", 100);
        gestionnaire.inscrireVoiture("V1");
        gestionnaire.inscrireVoiture("V2");
        gestionnaire.inscrireVoiture("V3");
        gestionnaire.demarrerCourse();

        Course course = gestionnaire.getCourse();
        System.out.println("========== COURSE CONCURRENTE ==========");
        System.out.println("Distance : " + course.getDistanceTotale() + " km");

        Classement classement = new Classement(); // classement partagé par tous les threads

        // un thread par voiture
        for (Participation p : course.getParticipations()) {
            Thread t = new Thread(new VoitureRunnable(p, course.getDistanceTotale(), classement));
            t.start();
        }
    }
}
