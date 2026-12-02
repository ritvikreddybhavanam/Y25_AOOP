package banking;

import banking.account.*;
import banking.adapter.*;
import banking.transaction.*;
import banking.behavioural.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== BANKING APPLICATION =====");

        // 1. ADAPTER PATTERN
        System.out.println("\n--- ADAPTER ---");

        PaymentGateway p1 =
                new PaymentAdapter(new PayPalGateway());

        PaymentGateway p2 =
                new PaymentAdapter(new StripeGateway());

        p1.pay(500);
        p2.pay(500);

        // 2. DECORATOR AND PROXY PATTERNS
        System.out.println("\n--- DECORATOR AND PROXY ---");

        TransactionProcessor processor =
                new BasicProcessor();

        processor = new LoggingDecorator(processor);
        processor = new TransactionProxy(processor);

        processor.process(new Transaction(5000));

        // 3. COMPOSITE PATTERN
        System.out.println("\n--- COMPOSITE ---");

        AccountGroup group = new AccountGroup();

        group.add(new SavingsAccount(10000));
        group.add(new SavingsAccount(20000));

        group.display();

        // 4. FLYWEIGHT DEMONSTRATION
        System.out.println("\n--- FLYWEIGHT ---");

        AccountType a =
                AccountTypeFactory.getType("Savings");

        AccountType b =
                AccountTypeFactory.getType("Savings");

        System.out.println("Shared object: " + (a == b));

        // 5. BRIDGE DEMONSTRATION
        System.out.println("\n--- BRIDGE ---");

        AccountNotification notification =
                new AccountNotification(new Email());

        notification.notifyCustomer();

        // 6. STRATEGY PATTERN
        System.out.println("\n--- STRATEGY ---");

        PaymentStrategy strategy = new BasicValidation();

        System.out.println(
                "Payment valid: " + strategy.validate(5000)
        );

        // 7. OBSERVER PATTERN
        System.out.println("\n--- OBSERVER ---");

        Observer customer = new Customer();
        Observer audit = new AuditLog();

        customer.update("Transaction completed");
        audit.update("Transaction completed");

        // 8. COMMAND PATTERN
        System.out.println("\n--- COMMAND ---");

        Command command =
                new DisputeCommand(new DisputeService());

        command.execute();

        // 9. CHAIN OF RESPONSIBILITY
        System.out.println("\n--- CHAIN OF RESPONSIBILITY ---");

        ValidationHandler h1 = new AmountCheck();
        ValidationHandler h2 = new BalanceCheck();

        h1.setNext(h2);

        h1.validate(5000);

        System.out.println("\n===== APPLICATION COMPLETED =====");
    }
}