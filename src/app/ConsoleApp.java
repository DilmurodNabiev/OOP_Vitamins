package app;

import command.AddBoosterCommand;
import command.CommandHistory;
import command.SetPackSizeCommand;
import decorator.BoosterDecorator;
import decorator.BoosterOption;
import factory.MultivitaminFactory;
import factory.VitaminCFactory;
import factory.VitaminD3Factory;
import factory.VitaminFactory;
import model.Order;
import model.PackSize;
import model.Vitamin;
import payment.CardPayment;
import payment.CashPayment;
import payment.Payment;
import payment.Receipt;

import java.util.List;

public class ConsoleApp {

    private final InputReader input = new InputReader();
    private final List<VitaminFactory> factories = List.of(
            new VitaminCFactory(),
            new VitaminD3Factory(),
            new MultivitaminFactory()
    );
    private final CommandHistory history = new CommandHistory();
    private Order order;

    public void run() {
        System.out.println("Welcome to Solaris Vitamins!");
        boolean shopping = true;
        while (shopping) {
            chooseVitamin();
            editOrder();
            shopping = askAnotherOrder();
        }
        System.out.println("Thank you for visiting Solaris Vitamins. Goodbye!");
    }

    private void editOrder() {
        boolean ordering = true;
        while (ordering) {
            System.out.println();
            System.out.println("What would you like to do next?");
            System.out.println("1. Add a booster");
            System.out.println("2. Choose pack size");
            System.out.println("3. Undo last change");
            System.out.println("4. Checkout");
            switch (input.readChoice(4)) {
                case 1 -> addBooster();
                case 2 -> choosePackSize();
                case 3 -> undo();
                default -> {
                    checkout();
                    ordering = false;
                }
            }
        }
    }

    private boolean askAnotherOrder() {
        System.out.println();
        System.out.println("Would you like to place another order?");
        System.out.println("1. Yes");
        System.out.println("2. No");
        return input.readChoice(2) == 1;
    }

    private void chooseVitamin() {
        history.clear();
        System.out.println();
        System.out.println("Please choose a vitamin:");
        for (int i = 0; i < factories.size(); i++) {
            System.out.println((i + 1) + ". " + factories.get(i).getMenuLabel());
        }
        int choice = input.readChoice(factories.size());
        order = new Order(factories.get(choice - 1).orderVitamin());
        showOrder();
    }

    private void addBooster() {
        System.out.println();
        System.out.println("Please choose a booster:");
        Vitamin current = order.getVitamin();
        BoosterOption[] options = BoosterOption.values();
        for (int i = 0; i < options.length; i++) {
            double extra = options[i].wrap(current).getPrice() - current.getPrice();
            System.out.printf("%d. %s (+$%.2f)%n", i + 1, options[i].getLabel(), extra);
        }
        System.out.println((options.length + 1) + ". Go back");
        int choice = input.readChoice(options.length + 1);
        if (choice == options.length + 1) {
            return;
        }
        BoosterOption option = options[choice - 1];
        if (current.contains(option.getLabel())) {
            System.out.println("Your order already contains " + option.getLabel() + ".");
            return;
        }
        BoosterDecorator booster = option.wrap(current);
        if (!booster.isAllowed()) {
            System.out.println("Sorry, Iron and Calcium cannot be combined because calcium reduces iron absorption.");
            return;
        }
        history.run(new AddBoosterCommand(order, booster));
        System.out.println(option.getLabel() + " has been added to your order.");
        showOrder();
    }

    private void choosePackSize() {
        System.out.println();
        System.out.println("Please choose a pack size:");
        PackSize[] sizes = PackSize.values();
        for (int i = 0; i < sizes.length; i++) {
            System.out.println((i + 1) + ". " + sizes[i].getLabel());
        }
        PackSize size = sizes[input.readChoice(sizes.length) - 1];
        if (size == order.getPackSize()) {
            System.out.println("This pack size is already selected.");
            return;
        }
        history.run(new SetPackSizeCommand(order, size));
        System.out.println("Pack size changed to " + size.getLabel() + ".");
        showOrder();
    }

    private void undo() {
        if (history.undoLast()) {
            System.out.println("Your last change has been undone.");
            showOrder();
        } else {
            System.out.println("There is nothing to undo.");
        }
    }

    private void checkout() {
        System.out.println();
        System.out.println("Here is your final order:");
        System.out.println(order.getSummary());
        System.out.println();
        System.out.println("Would you like to place this order?");
        System.out.println("1. Place the order");
        System.out.println("2. Cancel the order");
        if (input.readChoice(2) == 2) {
            System.out.println("Your order has been cancelled. No payment was taken.");
            return;
        }

        double total = order.getTotal();
        Payment payment = null;
        while (payment == null) {
            System.out.println();
            System.out.println("How would you like to pay?");
            System.out.println("1. Card");
            System.out.println("2. Cash");
            Payment chosen;
            if (input.readChoice(2) == 1) {
                chosen = new CardPayment();
            } else {
                System.out.printf("Your total is $%.2f. How much cash are you giving?%n", total);
                chosen = new CashPayment(input.readAmount());
            }
            if (chosen.pay(total)) {
                payment = chosen;
            }
        }
        new Receipt(order, payment).print();
        System.out.println("Your order has been placed successfully.");
    }


    private void showOrder() {
        System.out.println();
        System.out.println("Your order so far:");
        System.out.println(order.getSummary());
    }
}
