package codequest;
import java.util.Scanner;

public class NotSoSelfDriving {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int t = scan.nextInt(); // number of test cases

        for (int i = 0; i < t; i++) {
            String input = scan.next();
            String[] parts = input.split(":");
            double v = Double.parseDouble(parts[0]);
            double x = Double.parseDouble(parts[1]);

            double time = x / v; // time to reach the obstacle

            if (time <= 1.0) {
                System.out.println("SWERVE");
            } else if (time <= 5.0) {
                System.out.println("BRAKE");
            } else {
                System.out.println("SAFE");
            }
        }
        scan.close();
    }
}