package banking.adapter;

public class PayPalGateway {

    public void sendMoney(double amount) {
        System.out.println("PayPal Payment: Rs." + amount);
    }
}