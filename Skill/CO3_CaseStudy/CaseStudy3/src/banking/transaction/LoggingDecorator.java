package banking.transaction;

public class LoggingDecorator implements TransactionProcessor {

    private TransactionProcessor processor;

    public LoggingDecorator(TransactionProcessor processor) {
        this.processor = processor;
    }

    @Override
    public void process(Transaction t) {

        System.out.println("Logging transaction...");

        processor.process(t);

        System.out.println("Transaction logged.");
    }
}