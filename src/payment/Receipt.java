package payment;

import model.Order;

import java.time.LocalDate;

public class Receipt {

    private static int nextNumber = 1001;

    private final int orderNumber;
    private final LocalDate date;
    private final String summary;
    private final double total;
    private final Payment payment;

    public Receipt(Order order, Payment payment) {
        this.orderNumber = nextNumber++;
        this.date = LocalDate.now();
        this.summary = order.getSummary();
        this.total = order.getTotal();
        this.payment = payment;
    }
    public void print() {
        System.out.println();
        System.out.println("=========== RECEIPT ===========");
                System.out.println("Order number: " + orderNumber);
        System.out.println("Date: " + date);
        System.out.println(summary);
        System.out.println(payment.getPaidLine(total));
        System.out.println("===============================");
    }
}