package banking.behavioural;

public interface PaymentStrategy {
    boolean validate(double amount);
}

class HighValueValidation implements PaymentStrategy {

    @Override
    public boolean validate(double amount) {
        return amount > 0 && amount <= 100000;
    }
}


interface NotificationChannel {
    void send(String message);
}

class SMS implements NotificationChannel {

    @Override
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}

