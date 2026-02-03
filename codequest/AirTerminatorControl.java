package codequest;
import java.util.Scanner;
public class AirTerminatorControl {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int numberOfTestCases = scan.nextInt();
        scan.nextLine();
        for(int i =0; i<numberOfTestCases; i++){
            String[] data = scan.nextLine().split(" ");
            int numDataPoints = Integer.parseInt(data[1]);
            int[] datapoints = new int[numDataPoints];
            boolean low = false;
            boolean medium = false;
            boolean high = false;
            if(data[0].equals("FALSE")){
                for(int j = 0; j<numDataPoints; j++){
                    String dataString = scan.nextLine().trim();
                    int hour = Integer.parseInt(dataString.substring(0,2).trim())*60;
                    int min = Integer.parseInt(dataString.substring(3,5).trim());
                    datapoints[j] = hour+min;
                }
                if(numDataPoints>=36){
                    high = true;
                }else{
                    if(numDataPoints>=24){
                        medium = true;
                    }else{
                        if(numDataPoints>=12){
                            low = true;
                        }
                    }
                }
                int continuous = 1;
                int maxCount = 1;
                int reEnter = 1;
                for (int k = 0; k<datapoints.length-1; k++){
                    int diff = datapoints[k+1]-datapoints[k];
                    if(diff<0) diff += 1440;
                    if(diff == 15){
                        continuous++;
                    }else{
                        reEnter++;
                        if(continuous>maxCount) maxCount = continuous;
                        continuous = 1;
                    }
                }
                maxCount = Math.max(maxCount, continuous);
                if(maxCount>=12){
                    high = true;
                }else{
                    if(maxCount >=8){
                        medium = true;
                    }else{
                        if(maxCount >=4){
                            low = true;
                        }
                    }
                }
                if(reEnter>=8){
                    high = true;
                }else{
                    if(reEnter >=4){
                        medium = true;
                    }
                }

            }else{
                for(int j = 0; j<numDataPoints; j++){
                    String dataString = scan.nextLine();
                }
            }
            if(high == true){
                System.out.println("HIGH");
            }else{
                if(medium == true){
                    System.out.println("MEDIUM");
                }else{
                    if(low == true){
                        System.out.println("LOW");
                    }else{
                        System.out.println("NONE");
                    }
                }
            }
        }
    }   
}
