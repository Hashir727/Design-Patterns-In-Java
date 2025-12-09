package Adapter;

public class StripeAdapter implements PaymentGateway {
    private final StripeAPI stripe = new StripeAPI();

    @Override
    public void pay(double amount) {
        stripe.makePayment("USD", amount);
    }
}
