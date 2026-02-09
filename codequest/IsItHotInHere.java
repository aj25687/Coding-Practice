package codequest;
import java.util.Scanner;

public class IsItHotInHere {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int cases = scan.nextInt(); scan.nextLine();
        for(int i = 0; i<cases; i++){
            int cases2 = scan.nextInt(); scan.nextLine();
            for(int j = 0; j<cases2; j++){
                String[] temp = scan.nextLine().split(" ");
                double temperature = Double.parseDouble(temp[0]);
                if(temp[1].equals("F")){
                    temperature = (temperature-32)*5.0/9.0;
                    temperature = Math.round(temperature*=10.0)/10.0;
                    System.out.println(temp[0]+" "+temp[1]+" = "+temperature + " C");
                }else{
                    temperature = (temperature*9.0/5.0)+32;
                    temperature = Math.round(temperature*10.0)/10.0;
                    System.out.println(temp[0]+" "+temp[1]+" = "+temperature + " F");
                }
            }
        }
        scan.close();
    }
}
