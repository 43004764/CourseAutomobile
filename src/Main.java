public class Main {

    public static void main(String[] args) {
        MenuConsole menu = new MenuConsole(new GestionnaireCourses());
        if (args.length > 0 && args[0].equals("--auto")) {
            menu.lancerModeAuto();
        } else {
            menu.lancer();
        }
    }
}
