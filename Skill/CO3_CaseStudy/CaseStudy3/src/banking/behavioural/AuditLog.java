package banking.behavioural;

public class AuditLog implements Observer {

    @Override
    public void update(String message) {
        System.out.println("Audit Log: " + message);
    }
}
