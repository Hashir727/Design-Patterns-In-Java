package Adapter;

public class EasyPaisaAdapter implements PaymentGateway {
    private final EasyPaisaAPI easyPaisa = new EasyPaisaAPI();

    @Override
    public void pay(double amount) {
        int pkr = (int) (amount * 280);
        easyPaisa.initiate(pkr);
    }
}
