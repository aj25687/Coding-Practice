package codequest;
import java.util.Scanner;
public class Addiply {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int testCases = scan.nextInt(); scan.nextLine();

        for(int i = 0; i<testCases; i++){
            String nums = scan.nextLine();
            int space = nums.indexOf(" ");
            int num1 = Integer.parseInt(nums.substring(0, space));
            int num2 = Integer.parseInt(nums.substring(space+1));
            System.out.println((num1+num2)+" "+(num1*num2));
        }
        scan.close();
    }    
}
