//codequest said this is wrong 

package codequest;

import java.util.Scanner;

public class Leapyear {
    public static void main (String[] args){
        Scanner scan = new Scanner(System.in);
        int cases = scan.nextInt(); scan.nextLine();
        for(int i = 0; i<cases; i++){
            int inner = scan.nextInt(); scan.nextLine();
            for(int j = 0; j<inner; j++){
                int year = scan.nextInt(); scan.nextLine();
                if (year < 1582) {
                    System.out.println("NO");
                } else if (year % 400 == 0) {
                    System.out.println("YES");
                } else if (year % 100 == 0) {
                    System.out.println("NO");
                } else if (year % 4 == 0) {
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }
            }
        }
        scan.close();
    }
}
