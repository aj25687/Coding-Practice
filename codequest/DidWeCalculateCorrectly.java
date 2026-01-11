package codequest;
import java.util.Scanner;
public class DidWeCalculateCorrectly {
    public static void main(String [] args){
        Scanner scan = new Scanner(System.in);
        int testCase = scan.nextInt();
        scan.nextLine();
        for(int i = 0; i < testCase; i++){
          String eq = scan.nextLine();
          int answer = Integer.parseInt(eq.substring(eq.indexOf("=")+1));
          String expr = eq.substring(0,eq.indexOf("="));
          String [] equations = new String[expr.length()];
          for(int j = 0; j<expr.length();j++){
            equations[i] = expr.substring(j, j+1);
          }
          
        }
    }
}
