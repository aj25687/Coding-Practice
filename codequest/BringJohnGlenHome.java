package codequest;
import java.text.DecimalFormat;
import java.util.Scanner;
public class BringJohnGlenHome {
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int cases = scan.nextInt(); scan.nextLine();
        for(int i = 0; i<cases; i++){
            String[]nums = scan.nextLine().split(" ");
            for(int k = 0; k<nums.length; k++){
                // if (nums[k].indexOf("𝜋")>-1){
                //     double num = Double.parseDouble(nums[k].substring(0, nums[k].indexOf("π")))*Math.PI;
                //     String num2 = nums[k].substring(nums[k].indexOf("π"));
                //     if(num2.indexOf("+")>-1){
                //         num += Double.parseDouble(num2.substring(1));
                //     }else if(num2.indexOf("-")>-1){
                //         num -= Double.parseDouble(num2.substring(1));
                //     }else if(num2.indexOf("/")>-1){
                //         num /= Double.parseDouble(num2.substring(1));
                //     }
                //     nums[k] = String.valueOf(num);
                // }
            }
            double x = Double.parseDouble(nums[0]); //X0
            double y = Double.parseDouble(nums[1]); //Y0
            double h = Double.parseDouble(nums[2]); // constant step value
            double n = Double.parseDouble(nums[3]); //total num of itrations
            /*
            𝑦𝑛 = 𝑦𝑛−1 + ℎ ∗ (sin 𝑥𝑛−1/𝑥𝑛−1) 
            𝑥𝑛 = ℎ + 𝑥𝑛−1
            */
           for (int j = 0; j < n; j++) {
                double fx;
                if (x == 0) {
                    fx = 1.0; 
                } else {
                    fx = Math.sin(x) / x;
                }
                y=y+h*fx;
                x=x+h;
            }
            DecimalFormat df = new DecimalFormat("0.###");
            System.out.println(df.format(y)); 
        }
        scan.close();
    }
}