package banking.account;

import java.util.ArrayList;
import java.util.List;

public class AccountGroup implements Account {

    private List<Account> accounts = new ArrayList<>();

    public void add(Account account) {
        accounts.add(account);
    }

    @Override
    public double getBalance() {

        double total = 0;

        for (Account account : accounts) {
            total += account.getBalance();
        }

        return total;
    }

    @Override
    public void display() {

        for (Account account : accounts) {
            account.display();
        }

        System.out.println("Total Balance: Rs." + getBalance());
    }
}