package Adapter;

public class PaymentGatewayFactory {
    public static PaymentGateway getGateway(String method) {
        return switch (method.toLowerCase()) {
            case "stripe" -> new StripeAdapter();
            case "paypal" -> new PayPalAdapter();
            case "jazzcash" -> new JazzCashAdapter();
            case "easypaisa" -> new EasyPaisaAdapter();
            default -> throw new IllegalArgumentException("Unsupported Gateway");
        };
    }
}
