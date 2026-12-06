import java.util.List;
import java.util.Scanner;

public class ConsoleApp {

    private final Scanner scanner = new Scanner(System.in);
    private final List<VitaminFactory> factories = List.of(
            new VitaminCFactory(),
            new VitaminD3Factory(),
            new MultivitaminFactory()
    );
    private final CommandHistory history = new CommandHistory();
    private Order order;

    public void run() {
        System.out.println("Welcome to Solaris Vitamins!");
        chooseVitamin();
        boolean ordering = true;
        while (ordering) {
            System.out.println();
            System.out.println("What would you like to do next?");
            System.out.println("1. Add a booster");
            System.out.println("2. Choose pack size");
            System.out.println("3. Undo last change");
            System.out.println("4. Checkout");
            switch (readChoice(4)) {
                case 1 -> addBooster();
                case 2 -> choosePackSize();
                case 3 -> undo();
                default -> {
                    checkout();
                    ordering = false;
                }
            }
        }
        System.out.println("Thank you for visiting Solaris Vitamins. Goodbye!");
    }

    private void chooseVitamin() {
        System.out.println();
        System.out.println("Please choose a vitamin:");
        System.out.println("1. Vitamin C");
        System.out.println("2. Vitamin D3");
        System.out.println("3. Multivitamin");
        int choice = readChoice(factories.size());
        order = new Order(factories.get(choice - 1).orderVitamin());
        showOrder();
    }

    private void addBooster() {
        System.out.println();
        System.out.println("Please choose a booster:");
        System.out.println("1. Zinc (+$2.50)");
        System.out.println("2. Iron (+$3.00)");
        System.out.println("3. Calcium (+$2.00)");
        System.out.println("4. Go back");
        int choice = readChoice(4);
        if (choice == 4) {
            return;
        }
        Vitamin current = order.getVitamin();
        String name = switch (choice) {
            case 1 -> "Zinc";
            case 2 -> "Iron";
            default -> "Calcium";
        };
        if (current.contains(name)) {
            System.out.println("Your order already contains " + name + ".");
            return;
        }
        BoosterDecorator booster = switch (choice) {
            case 1 -> new ZincBooster(current);
            case 2 -> new IronBooster(current);
            default -> new CalciumBooster(current);
        };
        if (!booster.isAllowed()) {
            System.out.println("Sorry, Iron and Calcium cannot be combined because calcium reduces iron absorption.");
            return;
        }
        history.run(new AddBoosterCommand(order, booster));
        System.out.println(name + " has been added to your order.");
        showOrder();
    }

    private void choosePackSize() {
        System.out.println();
        System.out.println("Please choose a pack size:");
        PackSize[] sizes = PackSize.values();
        for (int i = 0; i < sizes.length; i++) {
            System.out.println((i + 1) + ". " + sizes[i].getLabel());
        }
        PackSize size = sizes[readChoice(sizes.length) - 1];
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
    }

    private void showOrder() {
        System.out.println();
        System.out.println("Your order so far:");
        System.out.println(order.getSummary());
    }

    private int readChoice(int max) {
        while (true) {
            System.out.print("Enter a number from 1 to " + max + ": ");
            if (!scanner.hasNextLine()) {
                System.out.println();
                System.out.println("No input received. Goodbye!");
                System.exit(0);
            }
            String line = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(line);
                if (choice >= 1 && choice <= max) {
                    return choice;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Sorry, that is not a valid option. Please try again.");
        }
    }
}
