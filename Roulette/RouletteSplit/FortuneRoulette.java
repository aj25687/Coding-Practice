package Roulette.RouletteSplit;
import java.util.Random;
import java.util.Scanner;

public class FortuneRoulette {
       public static void FortuneStyle(Scanner scan) {
        Random random = new Random();

        System.out.print("Pick a random number: ");
        int userNumber = scan.nextInt();
        scan.nextLine(); // Consume leftover newline

        int isOdd = userNumber % 2;
        int higherDeath = random.nextInt(2); // Random 0 or 1

        System.out.print("Choose a color: Red(1), Yellow(2), Blue(3), or Purple(4) : ");
        int choice = scan.nextInt();
        scan.nextLine(); // Consume leftover newline

        int isDead = random.nextInt(4) + 1; // Randomly select 1 to 4

        if (isDead == choice) {
            System.out.println("YOU ARE DEAD!");
        } else {
            if (isOdd == higherDeath) {
                System.out.print("Choose a shape: Square(1) or Circle(2) : ");
                int shape = scan.nextInt();
                scan.nextLine(); // Consume newline
                int shapeDeath = random.nextInt(2) + 1; // Randomly select 1 or 2

                if (shapeDeath == shape) {
                    System.out.println("YOU ARE DEAD!");
                } else {
                    System.out.println("Still Alive!");
                }
            } else {
                System.out.print("Choose a shape: Square(1), Circle(2), Triangle(3), or Rhombus(4) : ");
                int shape = scan.nextInt();
                scan.nextLine(); // Consume newline
                int shapeDeath = random.nextInt(4) + 1; // Randomly select 1 to 4

                if (shapeDeath == shape) {
                    System.out.println("YOU ARE DEAD!");
                } else {
                    System.out.println("Still Alive!");
                }
            }
        }
    }
}

