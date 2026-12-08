package payment;

public class CashPayment extends Payment {
    private final double cashGiven;
    public CashPayment(double cashGiven) {
        this.cashGiven = cashGiven;
    }
    @Override
    public boolean pay(double amount) {
        long givenCents = Math.round(cashGiven * 100);
        long amountCents = Math.round(amount * 100);
        if (givenCents < amountCents) {
            System.out.printf("Sorry, $%.2f is not enough. The total is $%.2f.%n", cashGiven, amount);
            return false;
        }
        System.out.printf("Cash received: $%.2f. Your change is $%.2f.%n", cashGiven, (givenCents -
                amountCents) / 100.0);
        return true;
    }
    @Override
    public String getMethodName() {
        return "cash";
    }
}
