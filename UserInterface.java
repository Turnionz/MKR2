public class UserInterface implements EventListener {
    @Override
    public void update(Boolean gotIn) {
        if (gotIn) {
            System.out.println("UserInterface. Ласкаво просимо!");
        } else {
            System.out.println("UserInterface. Помилка");
        }
    }
}
