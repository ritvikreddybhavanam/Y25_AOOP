package banking.behavioural;

public class Email implements NotificationChannel {

    @Override
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}
