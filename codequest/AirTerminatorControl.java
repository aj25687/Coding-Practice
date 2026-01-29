package codequest;
import java.util.Scanner;

public class AirTerminatorControl {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        if (!scan.hasNextInt()) return; 
        int numberOfTestCases = scan.nextInt();
        scan.nextLine();
        
        for(int i = 0; i < numberOfTestCases; i++){
            String[] data = scan.nextLine().split(" ");
            boolean isFriendly = data[0].equals("TRUE"); 
            int numDataPoints = Integer.parseInt(data[1]); 
            double[] datapoints = new double[numDataPoints];
            
            boolean low = false;
            boolean medium = false;
            boolean high = false;

            if(!isFriendly){ 
                for(int j = 0; j < numDataPoints; j++){
                    String dataString = scan.nextLine();
                    int hours = Integer.parseInt(dataString.substring(0, 2)); 
                    double minutes = Integer.parseInt(dataString.substring(3)) / 60.0; // Fix: Use 60.0
                    datapoints[j] = hours + minutes;
                }

                if(numDataPoints >= 36) high = true; 
                else if(numDataPoints >= 24) medium = true; 
                else if(numDataPoints >= 12) low = true; 

                // Criteria 2 & 3: Continuous points and Re-entries [cite: 24, 29]
                int currentContinuousGaps = 0;
                int maxContinuousGaps = 0;
                int reEnter = 1; // Start at 1 for the first entry

                for (int k = 0; k < datapoints.length - 1; k++){
                    // Using a small epsilon for double comparison safety
                    if(Math.abs((datapoints[k+1] - datapoints[k]) - 0.25) < 0.001){
                        currentContinuousGaps++;
                    } else {
                        reEnter++; 
                        currentContinuousGaps = 0;
                    }
                    if(currentContinuousGaps > maxContinuousGaps) {
                        maxContinuousGaps = currentContinuousGaps;
                    }
                }

                // Points = Gaps + 1 [cite: 26, 27, 28]
                int maxPointsInARow = (numDataPoints > 0) ? maxContinuousGaps + 1 : 0;

                if(maxPointsInARow >= 12) high = true; 
                else if(maxPointsInARow >= 8) medium = true; 
                else if(maxPointsInARow >= 4) low = true; 

                if(reEnter >= 8) high = true; 
                else if(reEnter >= 4) medium = true; 

            } else {
                // Skip lines for friendly aircraft [cite: 17]
                for(int j = 0; j < numDataPoints; j++) scan.nextLine();
            }

            // Output logic [cite: 85]
            if(high) System.out.println("HIGH");
            else if(medium) System.out.println("MEDIUM");
            else if(low) System.out.println("LOW");
            else System.out.println("NONE");
        }
    }
}