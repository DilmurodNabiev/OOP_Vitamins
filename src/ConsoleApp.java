import java.util.List;
import java.util.Scanner;

public class ConsoleApp {

    private final Scanner scanner = new Scanner(System.in);
    private final List<VitaminFactory> factories = List.of(
            new VitaminCFactory(),
            new VitaminD3Factory(),
            new MultivitaminFactory()
    );
    private Vitamin vitamin;

    public void run() {
        System.out.println("Welcome to Solaris Vitamins!");
        chooseVitamin();
        System.out.printf("Current price: $%.2f%n", vitamin.getPrice());
        System.out.println("Thank you for visiting Solaris Vitamins. Goodbye!");
    }

    private void chooseVitamin() {
        System.out.println();
        System.out.println("Please choose a vitamin:");
        System.out.println("1. Vitamin C");
        System.out.println("2. Vitamin D3");
        System.out.println("3. Multivitamin");
        int choice = readChoice(factories.size());
        vitamin = factories.get(choice - 1).orderVitamin();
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
