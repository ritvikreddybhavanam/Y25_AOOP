package banking.transaction;

public class BasicProcessor implements TransactionProcessor {

    @Override
    public void process(Transaction t) {
        System.out.println("Processing Rs." + t.amount);
    }
}