package codequest;

import java.util.Scanner;

public class FoveatedRendering {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int cases = scan.nextInt(); scan.nextLine();
        for(int i = 0; i<cases; i++){
            String[] coor = scan.nextLine().split(" ");
            int x = Integer.parseInt(coor[0]);
            int y = Integer.parseInt(coor[1]);
            
        }
        scan.close();
    }
}
