package banking.transaction;

public class TransactionProxy implements TransactionProcessor {

    private TransactionProcessor processor;

    public TransactionProxy(TransactionProcessor processor) {
        this.processor = processor;
    }

    @Override
    public void process(Transaction t) {

        if (t.amount <= 0) {
            System.out.println("Invalid transaction!");
            return;
        }

        if (t.amount > 100000) {
            System.out.println("Transaction limit exceeded!");
            return;
        }

        System.out.println("Security check passed.");

        processor.process(t);
    }
}