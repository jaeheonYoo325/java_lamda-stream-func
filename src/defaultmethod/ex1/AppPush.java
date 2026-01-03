package defaultmethod.ex1;

public class AppPush implements Notifier {
    @Override
    public void notify(String message) {
        System.out.println("[APP] " + message);
    }
}
