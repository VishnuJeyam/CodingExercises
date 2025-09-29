package patterns.strategy;
public class StrategyDemo {
    public static void main(String[] args) {
        PaymentContext context = new PaymentContext();
        context.setPaymentStrategy(new CreditCardPayment());
        context.payBill(500);
        context.setPaymentStrategy(new PayPalPayment());
        context.payBill(1000);
    }
}