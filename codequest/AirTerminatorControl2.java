package codequest;
import java.util.Scanner;

public class AirTerminatorControl2 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        if(!scan.hasNextInt()) return;
        int numberOfTestCases = scan.nextInt();
        scan.nextLine();
        
        for(int i = 0; i < numberOfTestCases; i++){
            String line = scan.nextLine();
            String[] data = line.split(" ");
            boolean isFriendly = data[0].equals("TRUE");
            int numDataPoints = Integer.parseInt(data[1]);
            
            int[] datapoints = new int[numDataPoints];
            boolean low = false, medium = false, high = false;

            if(!isFriendly) {
                for(int j = 0; j < numDataPoints; j++){
                    String dataString = scan.nextLine();
                    int hour = Integer.parseInt(dataString.substring(0,2)) * 60;
                    int min = Integer.parseInt(dataString.substring(3));
                    datapoints[j] = hour + min;
                }

                // 1. Total Points Criteria
                if(numDataPoints >= 36) high = true;
                else if(numDataPoints >= 24) medium = true;
                else if(numDataPoints >= 12) low = true;

                // 2. Continuous & Occasions Criteria
                int continuous = 1;
                int maxCount = 1;
                int occasions = 1; 

                for (int k = 0; k < datapoints.length - 1; k++){
                    if(datapoints[k+1] - datapoints[k] == 15){
                        continuous++;
                    } else {
                        occasions++;
                        continuous = 1;
                    }
                    if(continuous > maxCount) maxCount = continuous;
                }
                
                // Use separate IFs so they don't block each other
                if(maxCount >= 12) high = true;
                if(maxCount >= 8) medium = true;
                if(maxCount >= 4) low = true;

                if(occasions >= 8) high = true;
                if(occasions >= 4) medium = true;

                // Output based on highest flag set
                if(high) System.out.println("HIGH");
                else if(medium) System.out.println("MEDIUM");
                else if(low) System.out.println("LOW");
                else System.out.println("NONE");

            } else {
                // IMPORTANT: Must consume the lines and print NONE for friendly aircraft
                for(int j = 0; j < numDataPoints; j++) scan.nextLine();
                System.out.println("NONE");
            }
        }
    }   
}