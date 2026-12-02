package banking.adapter;

public class PaymentAdapter implements PaymentGateway {

    private PayPalGateway paypal;
    private StripeGateway stripe;

    public PaymentAdapter(PayPalGateway paypal) {
        this.paypal = paypal;
    }

    public PaymentAdapter(StripeGateway stripe) {
        this.stripe = stripe;
    }

    @Override
    public void pay(double amount) {

        if (paypal != null) {
            paypal.sendMoney(amount);
        } else {
            stripe.makePayment((int) (amount * 100));
        }
    }
}