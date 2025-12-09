package Adapter;

public class StripeAPI {
    public void makePayment(String currency, double amount) {
        System.out.println("Stripe Payment: " + amount + " " + currency);
    }
}
