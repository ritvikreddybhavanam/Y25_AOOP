package banking.behavioural;

public class BasicValidation implements PaymentStrategy {

    @Override
    public boolean validate(double amount) {
        return amount > 0;
    }
}
