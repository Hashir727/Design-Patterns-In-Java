package Adapter;

// Allows incompatible classes to work together
// Single unified API
// Scalable
public class Main {
    public static void main(String[] args) {
        PaymentGateway payment1 = PaymentGatewayFactory.getGateway("paypal");
        payment1.pay(100); // Works on PayPal

        PaymentGateway payment2 = PaymentGatewayFactory.getGateway("stripe");
        payment2.pay(150); // Works on PayPal

        PaymentGateway payment3 = PaymentGatewayFactory.getGateway("jazzcash");
        payment3.pay(50); // USD -> PKR conversion internally

        PaymentGateway payment4 = PaymentGatewayFactory.getGateway("easypaisa");
        payment4.pay(75);
    }
}
