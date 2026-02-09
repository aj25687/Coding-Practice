package codequest;
import java.util.Scanner;
public class AnimalFarm {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int tests = scan.nextInt(); scan.nextLine();
        for(int i = 0; i<tests; i++){
            String[] a = scan.nextLine().split(" ");
            int totalLegs = Integer.parseInt(a[0])*2 + Integer.parseInt(a[1])*4 + Integer.parseInt(a[2])*4;
            System.out.println(totalLegs);;
        }
        scan.close();
    }   
}
