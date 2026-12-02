package banking.behavioural;

public class Customer implements Observer {

    @Override
    public void update(String message) {
        System.out.println("Customer Notification: " + message);
    }
}
