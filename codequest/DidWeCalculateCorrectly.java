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
            if((equations[i] == "0" || equations[i] == "1" || equations[i] == "2"|| equations[i] == "3"|| equations[i] == "4"|| equations[i] == "5"|| equations[i] == "6"|| equations[i] == "7"|| equations[i] == "8"|| equations[i] == "9")
            || ((equations[i-1] == "0" || equations[i-1] == "1" || equations[i-1] == "2"|| equations[i-1] == "3"|| equations[i-1] == "4"|| equations[i-1] == "5"|| equations[i-1] == "6"|| equations[i-1] == "7"|| equations[i-1] == "8"|| equations[i-1] == "9"))){
              
            }
          }
          
        }
    }
}
