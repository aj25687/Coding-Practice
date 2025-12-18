package codequest;
import java.util.Scanner;

public class LockheedMartin {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Read the number of test cases
        int numberOfTestCases = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character
        
        // Iterate through each test case
        for (int i = 0; i < numberOfTestCases; i++) {
            int number = Integer.parseInt(scanner.nextLine());
            if(number%7 == 0 && number%3 == 0){
                System.out.println("LOCKHEEDMARTIN");
            }else{
                if(number%7 == 0){
                    System.out.println("MARTIN");
                }else{
                    if(number%3 == 0){
                        System.out.println("LOCKHEED");
                    }else{
                        System.out.println(number);
                    }
                }
            }
            
        }
        
        scanner.close();
    }
}