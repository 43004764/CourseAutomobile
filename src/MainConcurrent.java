import java.util.ArrayList;
import java.util.List;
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
        List<String> noms = new ArrayList<>();
        for (Participation part : course.getParticipations()) {
            noms.add(part.getVoiture().getNom());
        }
        System.out.println("Participants : " + String.join(", ", noms));

        Classement classement = new Classement();
        List<Thread> threads = new ArrayList<>();
        for (Participation p : course.getParticipations()) {
            Thread t = new Thread(new VoitureRunnable(p, course.getDistanceTotale(), classement));
            threads.add(t);
            t.start();
        }
    try {
        for (Thread t : threads) {
        t.join();
        }
    } catch (InterruptedException e) {
        System.out.println("Attente interrompue : classement final indisponible.");
        Thread.currentThread().interrupt();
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
