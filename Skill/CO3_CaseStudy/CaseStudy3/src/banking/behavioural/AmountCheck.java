package banking.behavioural;

public class AmountCheck extends ValidationHandler {

    @Override
    public boolean validate(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return false;
        }

        System.out.println("Amount validation passed.");

        return next == null || next.validate(amount);
    }
}
