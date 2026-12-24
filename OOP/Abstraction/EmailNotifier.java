
interface Notifier {
    void send(String message);
}

public class EmailNotifier implements Notifier {

    @Override
    public void send(String message) {
        // Connects to an SMTP server, authenticates, and streams the
        // message. None of this is visible to code that calls send().
        System.out.println("Emailing: " + message);
    }
}