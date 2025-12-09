package Adapter;

public class JazzCashAdapter implements PaymentGateway {
    private final JazzCashAPI jazz = new JazzCashAPI();

    @Override
    public void pay(double amount) {
        int pkr = (int) (amount * 280);
        jazz.transferPKR(pkr);
    }
}
