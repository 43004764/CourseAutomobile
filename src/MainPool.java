import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MainPool {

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
        System.out.println("===== COURSE CONCURRENTE (POOL DE 3 THREADS) =====");
        System.out.println("Distance : " + course.getDistanceTotale() + " km");

        Classement classement = new Classement();
        ExecutorService pool = Executors.newFixedThreadPool(3);

        for (Participation p : course.getParticipations()) {
            pool.submit(new VoitureRunnable(p, course.getDistanceTotale(), classement));
        }

        pool.shutdown();
        try {
            if (!pool.awaitTermination(1, TimeUnit.MINUTES)) {
                pool.shutdownNow();
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
            System.out.println("Attente interrompue : classement final indisponible.");
            return;
        }

        System.out.println("============== CLASSEMENT ==============");
        int rang = 1;
        for (Voiture v : classement.getArrivees()) {
            System.out.println(rang + ". " + v.getNom());
            rang++;
        }
    }
}
