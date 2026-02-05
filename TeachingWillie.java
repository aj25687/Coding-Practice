import java.util.Scanner;

public class TeachingWillie

{public static void main(String[]args){
        Scanner scan = new Scanner(System.in);

        String devname = "Avantika";

        System.out.println("What is your name?");
        String name = scan.nextLine();
        System.out.println("Hello "+ name+"!");
        int age = 15;
        double favDecimal = 0.00001;
        System.out.println(favDecimal);
        //doubles allow you to use decimal points!
 
        boolean isAlive = true;
        boolean isCharged = false;
        isAlive = isCharged;
        // type name = value;
        //booleans are either true or false. if you do not set them to anything, they equal false:
       

        if(isAlive){
            System.out.println(name + " is Alive");
        }else{
            System.out.println(name + " is not alive");
        }
        System.out.println("Goodbye!");

        if(age >= 16){ 
            System.out.println("You can drive");
        }

        if(devname == "Avantika"){
            System.out.println("this will never print");
        }

        //programiz.com or smth like that 
        int x = 10;
        int y = 4;
        int z = 6;
        if(x>=y){
            int temp = y;
            y = x;
            x = temp;
        }
        if(y>=z){
            int temp = z;
            z = y;
            y = temp;
        }
        System.out.println(x+" "+y+" "+z);

        scan.close();
    }


}