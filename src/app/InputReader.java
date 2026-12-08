package app;

import java.util.Scanner;

public class InputReader {

    private final Scanner scanner = new Scanner(System.in);

    public int readChoice(int max) {
        while (true) {
            System.out.print("Enter a number from 1 to " + max + ": ");
            String line = readLine();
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

    public double readAmount() {
        while (true) {
            System.out.print("Enter the amount: $");
            String line = readLine();
            try {
                double amount = Double.parseDouble(line);
                if (amount > 0 && Double.isFinite(amount)) {
                    return amount;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Sorry, please enter a positive amount, for example 20 or 15.50.");
        }
    }

    private String readLine() {
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.out.println("No input received. Goodbye!");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }
}
