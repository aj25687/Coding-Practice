package codequest;
import java.util.Arrays;
import java.util.Scanner;

public class autocorrect{

     public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int numberOfTestCases = scan.nextInt();
        scan.nextLine();
        for(int t =0; t<numberOfTestCases; t++){
            String[] temp = scan.nextLine().split(" ");
            int[] nums = new int[temp.length];
            for(int j = 0; j<temp.length; j++){
                nums[j] = Integer.parseInt(temp[j]);
            }
            int d = nums[0];
            int w = nums[1];
            String[] dictionary = new String[d];
            String[] words = new String[w];
            for(int i =0; i<d; i++){
                dictionary[i] = scan.nextLine();
            }
            char[][] charDict = Arrays.stream(dictionary).map(String::toCharArray).toArray(char[][]::new);
            for(int i =0; i<w; i++){
                words[i] = scan.nextLine();
            }
            scan.close();
            for(int i = 0; i<w; i++){
                String word = words[i];
                char[] lettersw = word.toCharArray();
                int dict = 0;
                int[] diff = new int[d];
                for(int j = 0; j<d; j++){
                    int wordlength = lettersw.length;
                    int diclength = charDict[j].length;
                    for(int k = 0; k<Math.min(wordlength, diclength); k++){
                        if(!(lettersw[k]==(charDict[j][k]))){
                            diff[j]++;
                        }
                    }
                    diff[j] += (Math.max(wordlength, diclength) - Math.min(wordlength, diclength));
                }
                int minindex=0;
                for (int l = 1; l < diff.length; l++) {
                    if (diff[l] < diff[minindex]) {
                        minindex = l; 
                    }
                }
                System.out.println(dictionary[minindex]);
            }
        }
    }
} 