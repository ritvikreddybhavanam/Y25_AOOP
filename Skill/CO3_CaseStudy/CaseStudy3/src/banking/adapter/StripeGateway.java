package banking.adapter;

public class StripeGateway {

    public void makePayment(int amount) {
        System.out.println("Stripe Payment: " + amount + " paise");
    }
}