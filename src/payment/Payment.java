package payment;

public abstract class Payment {
    public abstract boolean pay(double amount);
    public abstract String getMethodName();
    public String getPaidLine(double amount) {
        return String.format("Paid $%.2f by %s.", amount, getMethodName());
    }
}
