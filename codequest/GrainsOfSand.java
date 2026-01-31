package codequest;
import java.math.BigInteger;
import java.util.Scanner;

public class GrainsOfSand {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int numCases = scan.nextInt(); scan.nextLine();
        for(int i = 0; i<numCases; i++){
            int nums = scan.nextInt(); scan.nextLine();
            BigInteger total = new BigInteger("0");
            for(int j = 0; j<nums; j++){
                BigInteger largeInt = new BigInteger(scan.nextLine());
                total = total.add(largeInt);
            }
            System.out.println(total);

        }
        scan.close();
    }
    
}
