public class StrategyMain {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(40);
        cart.addItem(60);

        cart.setPaymentStrategy(new CreditCardPayment()); cart.pay();
        cart.setPaymentStrategy(new PayPalPayment()); cart.pay();
        cart.setPaymentStrategy(new UPIPayment()); cart.pay();
        cart.setPaymentStrategy(new CryptoPayment()); cart.pay();
    }
}