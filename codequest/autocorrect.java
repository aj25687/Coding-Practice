package codequest;
import java.util.Scanner;

public class Autocorrect {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int numberOfTestCases = scan.nextInt();
        scan.nextLine();

        for (int t = 0; t < numberOfTestCases; t++) {
            String[] temp = scan.nextLine().split(" ");
            int d = Integer.parseInt(temp[0]);
            int w = Integer.parseInt(temp[1]);

            String[] dictionary = new String[d];
            for (int i = 0; i < d; i++) {
                dictionary[i] = scan.nextLine();
            }

            for (int i = 0; i < w; i++) {
                String word = scan.nextLine();
                int minDiff = Integer.MAX_VALUE;
                String bestMatch = "";

                for (int j = 0; j < d; j++) {
                    // Only compare dictionary words of the exact same length
                    if (dictionary[j].length() == word.length()) {
                        int diff = 0;
                        for (int k = 0; k < word.length(); k++) {
                            if (word.charAt(k) != dictionary[j].charAt(k)) {
                                diff++;
                            }
                        }
                        if (diff < minDiff) {
                            minDiff = diff;
                            bestMatch = dictionary[j];
                        }
                    }
                }
                System.out.println(bestMatch);
            }
        }
        scan.close();
    }
}