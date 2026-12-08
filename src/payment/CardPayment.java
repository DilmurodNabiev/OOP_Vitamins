package payment;

public class CardPayment extends Payment {
    @Override
    public boolean pay(double amount) {
        System.out.println("Connecting to the card terminal...");
        System.out.printf("Card payment of $%.2f has been approved.%n", amount);
        return true;
    }
    @Override
    public String getMethodName() {
        return "card";
    }
}