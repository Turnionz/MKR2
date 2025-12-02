public class AuthModule implements EventListener {
    public void AuthAttempt(Boolean status) {
        EventManager.getInstance().statusUpdate(status);
    }

    @Override
    public void update(Boolean gotIn) {
        if (gotIn) {
            System.out.println("AuthModule. Авторизація успішна");
        } else {
            System.out.println("AuthModule. Авторизація не вийшла");
        }
    }
}
