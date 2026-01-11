package codequest;

import java.util.Scanner;
import java.util.Arrays;

public class anagram {
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int cases = scan.nextInt(); scan.nextLine();
        for(int i = 0; i<cases; i++){
            String wordsUser = scan.nextLine();
            String [] words = wordsUser.split("\\|");
            String [] word1 = new String[words[0].length()];
            int j = 0;
            for(String filler : word1){
                word1[j] = words[0].substring(j, j+1);
                j++;
            }
            String [] word2 = new String[words[1].length()];
            j = 0;
            for(String filler2 : word2){
                word2[j] = words[1].substring(j, j+1);
                j++;
            }
            Arrays.sort(word1);
            Arrays.sort(word2);
            int counter = 0;
            for(int l = 0; l<word1.length(); l++){
                if(word1[l].equals(word2[l]){
                    counter++
                }
            }
            
            if(counter=word1.length && !words[0].equals(words[1])){
                System.out.println(words[0]+"|"+words[1]+" = ANAGRAM");
            }else{
                System.out.println(words[0]+"|"+words[1]+" = NOT AN ANAGRAM");
            }
        }
    }
}
