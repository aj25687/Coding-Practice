package codequest;
import java.util.Scanner;
public class EndianHandler{
    //01010101
    //01234567
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int cases = scan.nextInt(); scan.nextLine();
        for(int i = 0; i<cases; i++){
            int decimalNumber =0;
            String[] bit = scan.nextLine().split(" ");
            if(bit[1].equals("BIG")){
                decimalNumber = Integer.parseInt(bit[0], 16);
            }else{
                //todo

                String reversed = bit[0].substring(6)+bit[0].substring(4,6)+bit[0].substring(2,4)+bit[0].substring(0,2);
                decimalNumber = Integer.parseInt(reversed, 16);
            }
            System.out.println(decimalNumber);
        }
    }
}