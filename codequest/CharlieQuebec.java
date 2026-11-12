package codequest;

import java.util.Scanner;
public class CharlieQuebec {
public static void main(String[] args) {
    // Map of code words based on the provided table 
    Scanner scan = new Scanner(System.in);
    int cases = scan.nextInt(); scan.nextLine();
    for(int a = 0; a<cases; a++){
    int cases2 = scan.nextInt(); scan.nextLine();
    for(int b = 0; b<cases2; b++){
    String phonetic[] = {"Alpha","Bravo","Charlie","Delta","Echo","Foxtrot","Golf","Hotel","India","Juliet","Kilo","Lima","Mike","November","Oscar","Papa","Quebec","Romeo","Sierra","Tango","Uniform","Victor","Whiskey","Xray","Yankee","Zulu"};
    String input = scan.nextLine();
    StringBuilder result = new StringBuilder();
    String[] words = input.toUpperCase().split(" "); 

    for (int i = 0; i < words.length; i++) {
        char[] letters = words[i].toCharArray();
        for (int j = 0; j < letters.length; j++) {
            result.append(phonetic[letters[j] - 'A']);
            if (j < letters.length - 1) result.append("-"); 
        }
        if (i < words.length - 1) result.append(" "); 
    }
    System.out.println(result.toString()); 
    }
}
    }
}