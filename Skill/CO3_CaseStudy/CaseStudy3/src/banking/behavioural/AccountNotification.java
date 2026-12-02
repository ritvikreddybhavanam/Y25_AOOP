package banking.behavioural;

public class AccountNotification {

    private NotificationChannel channel;

    public AccountNotification(NotificationChannel channel) {
        this.channel = channel;
    }

    public void notifyCustomer() {
        channel.send("Bank transaction completed.");
    }
}
