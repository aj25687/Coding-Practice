package codequest;

import java.util.Scanner;

public class CharlieQuebec {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int cases = scan.nextInt();
        scan.nextLine();
        for(int i = 0; i<cases; i++){
            int lines = scan.nextInt();
            scan.nextLine();
            for(int j = 0; j<lines; j++){
                String usecase = scan.nextLine();
                String word[] = new String[usecase.length()];
                for(int k = 0; k<usecase.length(); k++){
                    word[0] = usecase.substring(k, k+1);
                }
                String nato[] = {"Alpha","Bravo","Charlie","Delta","Echo","Foxtrot","Golf","Hotel","India","Juliet","Kilo","Lima","Mike","November","Oscar","Papa","Quebec","Romeo","Sierra","Tango","Uniform","Whiskey","Xray","Yankee","Zulu"};
            }
        }
        scan.close();
    }
}
