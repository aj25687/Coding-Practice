package adventOfCode;

//import java.io.File;
//import java.io.FileNotFoundException;
import java.util.Scanner;

public class DayOne {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String rotation = scan.nextLine();
        int pos = 50;
        int counter = 0;
        while(rotation !=" "){
            String direction = rotation.substring(0,1);
            if(direction.equals("L")){
                pos -= Integer.parseInt(rotation.substring(1));
                while(pos <0){
                    pos += 100;
                }
            }else{
                pos += Integer.parseInt(rotation.substring(1));
                while(pos >100){
                    pos -= 100;
                }
            }
            if(pos == 0){
                counter ++;
                System.out.println(counter);
            }
        }
        scan.close();
    }
}
