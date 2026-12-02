package banking.behavioural;

public class BalanceCheck extends ValidationHandler {

    @Override
    public boolean validate(double amount) {

        if (amount > 50000) {
            System.out.println("Insufficient balance.");
            return false;
        }

        System.out.println("Balance validation passed.");

        return next == null || next.validate(amount);
    }
}
