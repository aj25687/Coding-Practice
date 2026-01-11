package codequest;

import java.util.Scanner;

public class anagram {
    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int cases = scan.nextInt(); scan.nextLine();
        for(int i = 0; i<cases; i++){
            String [] words = scan.nextLine().split("|");
            StringBuilder word1 = new StringBuilder(words[0]);
            StringBuilder word2 = new StringBuilder(words[1]);

            if(word1.equals(word2.reverse())){
                System.out.print(" = ANAGRAM");
            }else{
                System.out.print(" NOT AN ANAGRAM");
            }
        }
    }
}
