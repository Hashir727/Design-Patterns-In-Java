package Adapter;

public class PayPalAdapter implements PaymentGateway {
    private final PayPalAPI paypal = new PayPalAPI();

    @Override
    public void pay(double amount) {
        paypal.sendMoney(amount);
    }
}
