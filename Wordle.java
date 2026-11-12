/*
 * Simulates the popular NYT game Wordle
 * @version 4-30-25
 * @author AvantikaJain
 */

 import java.util.Scanner;

 public class Wordle {
     public static void main(String[] args) {
         Scanner scan = new Scanner(System.in);
         String[][] guesses = {
             {" ", " ", " ", " ", " "},
             {" ", " ", " ", " ", " "},
             {" ", " ", " ", " ", " "},
             {" ", " ", " ", " ", " "},
             {" ", " ", " ", " ", " "},
             {" ", " ", " ", " ", " "}
         };
        boolean isValid = false;
        int leftToGuess = 5;
        String userAnswer = " ";

       while (true) {
            System.out.print("Enter The Word: ");
            userAnswer = scan.nextLine().trim();
            if (userAnswer.length() == 5 && userAnswer.matches("[a-zA-Z]{5}")) {
                break;
            } else {
                System.out.println("Invalid, Try Again");
            }
        }
         userAnswer = userAnswer.toUpperCase();
         String[] answer = {" ", " ", " ", " ", " "};
         String userGuess = " ";
         System.out.println("\f");
 
         for (int i = 0; i < 5; i++) {
             answer[i] = String.valueOf(userAnswer.charAt(i));
         }
         int turn = 0;   
        for(int i=1;i<=6;i++){
            isValid = false;
            while(isValid == false){
            System.out.print("Enter Guess Number "+i+" :");
            userGuess = scan.nextLine(); 
            if(userGuess.length() == 5 && userGuess.matches("[a-zA-Z]{5}")){
                isValid = true;
            }else{
                System.out.println("Invalid, Try Again");
            }
            }
         userGuess = userGuess.toUpperCase();     
         leftToGuess = checkTheLetters(guesses, answer, userGuess, turn, leftToGuess);
         turn++;
         if(leftToGuess<=0){
            System.out.println("You win!");
            return;
         }
    }
        System.out.println("You Lose! The word was "+String.join("", answer)+".");
        scan.close();
        return;
}

private static int checkTheLetters(String[][] guesses, String[] answer, String userGuess, int turn, int leftToGuess) {
        leftToGuess = 5;
        for (int i = 0; i < 5; i++) {
             guesses[turn][i] = String.valueOf(userGuess.charAt(i));
         } 
         boolean[] isUsed = new boolean[5];

         for (int i = 0; i < 5; i++) {
        if (guesses[turn][i].equals(answer[i])) {
            if (guesses[turn][i].contains("\u001B[42m")) continue;
            guesses[turn][i] = "\u001B[42m" + guesses[turn][i] + "\u001B[0m"; // Green
            isUsed[i] = true; 
            leftToGuess--;
        }
    }

    // yellow?
    for (int i = 0; i < 5; i++) {
        if (guesses[turn][i].contains("\u001B[42m")) continue;

        for (int j = 0; j < 5; j++) {
            if (!isUsed[j] && guesses[turn][i].equals(answer[j])) {
                guesses[turn][i] = "\u001B[43m" + guesses[turn][i] + "\u001B[0m"; // Yellow
                isUsed[j] = true;
                break;
            }
        }
    }
    board(guesses);
    return leftToGuess;
}
     private static void board(String[][] guesses) {
         System.out.println("\f___________");
         for (int row = 0; row < guesses.length; row++) {
             System.out.println("|" + guesses[row][0] + "|" + guesses[row][1] + "|" + guesses[row][2] + "|" + guesses[row][3] + "|" + guesses[row][4] + "|");
             if (row != guesses.length - 1) {
                 System.out.println("|-|-|-|-|-|");
             }
         }
         System.out.println("-----------\n");
     }
 }