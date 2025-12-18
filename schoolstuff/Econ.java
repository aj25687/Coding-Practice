package schoolstuff;
import java.util.Scanner;

public class Econ {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double initialBalance = 500000;

        System.out.print("Enter your guessed annual growth rate (as a percentage, e.g., 10 for 10%): ");
        double ratePercent = scanner.nextDouble();
        double growthFactor = 1 + (ratePercent / 100); // e.g., 10% -> 1.10

        double balance = initialBalance;

        System.out.println("\nYear-by-Year Portfolio Balance:");
        System.out.println("--------------------------------");

        for (int year = 1; year <= 10; year++) {
            balance *= growthFactor;

            // Withdraw $10,000 from years 3 to 9
            if (year >= 3 && year <= 9) {
                balance -= 10000;
            }

            // Format output
            System.out.printf("Year %2d: $%,.2f%n", year, balance);

            // Check for negative balance
            if (balance < 0) {
                System.out.println("All money lost, balance is negitive");
                break;
            }
        }
        scanner.close();
    }
}
