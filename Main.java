public class Main {
    public static void main(String[] args) {
        EventManager manager = EventManager.getInstance();

        AuthModule authModule = new AuthModule();
        LogModule loginModule = new LogModule();
        UserInterface userInterface = new UserInterface();

        manager.addListener(userInterface);
        manager.addListener(loginModule);
        manager.addListener(authModule);

        authModule.AuthAttempt(false);
        System.out.println("------------------");
        authModule.AuthAttempt(true);
    }
}