import java.util.Scanner;
public class Euclid {
    public static void main(String [] args){
        Scanner scan = new Scanner(System.in);

        int testCase = scan.nextInt();
        scan.nextLine();

        for(int i = 0; i < testCase; i++){
            String userNums = scan.nextLine();
            int comma = userNums.indexOf(",");
            int num1 = Integer.parseInt(userNums.substring(0, comma));
            int num2 = Integer.parseInt(userNums.substring(comma+1));
            int minuend = Math.max(num1, num2);
            int subtrahend = Math.min(num1, num2);
            int difference = minuend - subtrahend; 
            System.out.println(minuend+"-"+subtrahend+"="+difference);

           
            do{
                minuend = Math.max(subtrahend, difference);
                subtrahend = Math.min(subtrahend, difference);
                difference = minuend - subtrahend;
                System.out.println(minuend+"-"+subtrahend+"="+difference);

            }while(difference >= 1);
            if(subtrahend == 1 && minuend == 1){
                System.out.println("COPRIME");
            }else{
                System.out.println("NOT COPRIME");
            }
        }
        scan.close();
    }
}
