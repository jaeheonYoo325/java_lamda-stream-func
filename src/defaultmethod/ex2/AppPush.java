package defaultmethod.ex2;

public class AppPush implements Notifier {
    @Override
    public void notify(String message) {
        System.out.println("[APP] " + message);
    }
}
