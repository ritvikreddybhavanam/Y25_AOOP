package banking.account;

public class SavingsAccount implements Account {

    private double balance;

    public SavingsAccount(double balance) {
        this.balance = balance;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public void display() {
        System.out.println("Savings Account: Rs." + balance);
    }
}