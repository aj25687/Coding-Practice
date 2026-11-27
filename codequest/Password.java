package codequest;
import java.util.Scanner;

public class Password {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        scanner.nextLine(); 

        for (int i = 0; i < t; i++) {
            String password = scanner.nextLine();
            boolean hasUppercase = false;
            boolean hasLowercase = false;
            boolean hasDigit = false;
            boolean hasSpecialChar = false;
            boolean hasTooManyRepeats = false;

            if (password.length() >= 8) {
                char[] pwArray = password.toCharArray();

                for (int j = 0; j < pwArray.length; j++) {
                    char c = pwArray[j];

                    if (Character.isUpperCase(c)) {
                        hasUppercase = true;
                    } else if (Character.isLowerCase(c)) {
                        hasLowercase = true;
                    } else if (Character.isDigit(c)) {
                        hasDigit = true;
                    } else if (!Character.isLetterOrDigit(c)) {
                        hasSpecialChar = true;
                    }

                    if (j < pwArray.length - 2 && c == pwArray[j + 1] && c == pwArray[j + 2]) {
                        hasTooManyRepeats = true;
                    }
                }

                int count = 0;
                if (hasUppercase) count++;
                if (hasLowercase) count++;
                if (hasDigit) count++;
                if (hasSpecialChar) count++;

                if (count >= 3 && !hasTooManyRepeats) {
                    System.out.println("VALID");
                } else {
                    System.out.println("INVALID");
                }
            } else {
                System.out.println("INVALID");
            }
        }
        scanner.close();
    }
}