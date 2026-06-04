package strategy;

public class StrategyImpl {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        // Choose a payment strategy
        PaymentStrategy creditCardPayment = new CreditCardPayment("1234-5678-9876-5432");
        PaymentStrategy paypalPayment = new PayPalPayment("john.doe@example.com");

        // Set the payment strategy in the shopping cart
        cart.setPaymentStrategy(creditCardPayment);

        // Perform the checkout
        cart.checkout(100);

        // Change the payment strategy dynamically
        cart.setPaymentStrategy(paypalPayment);

        // Perform another checkout with the new strategy
        cart.checkout(50);
    }
}
