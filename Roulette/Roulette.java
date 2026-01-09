package Roulette;
/*
 * Roulette Wheel
 * 
 * @version 10-30-25
 * @author AvantikaJain
 * 
 * Note: inspired by a plane ride to orlando
 */

import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.lang.Math;
 
 public class Roulette {
    static HashMap<Integer, Integer> playerBalances = new HashMap<>();
    int playerBetNum[];
    static HashMap<Integer, Integer> playerBets = new HashMap<>();
    static HashMap<Integer, Integer> playerBetAmount = new HashMap<>();
    static int numPlayers;

    private static HashMap<Integer, HashMap<Integer, String>> playerBetMap = new HashMap<>();
     public static String cont = null;
     public static int userChoice = 0;
     public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
 
         System.out.println("\fRoulette Options: \nClassic Russian Roulette: 1\nFortune-Style: 2\nMultiplayer Russian Roulette: 3\nCasino(American)-Style Roulette: 4");
         System.out.print("What will you choose? ");
         userChoice = scan.nextInt();
         scan.nextLine();
         System.out.println();
          
         switch (userChoice) {
             case 1: Classic(scan); break;
             case 2: FortuneStyle(scan);break;
             case 3: Multiplayer(scan); break;
             case 4: BettingRoulette(scan); break;
             default: System.out.println("Invalid choice. Exiting...");
         }
         scan.close();
 } 
 public static void BettingRoulette(Scanner scan) {

    System.out.print("Enter number of players: ");
    numPlayers = scan.nextInt();
    scan.nextLine(); // Consume newline

    System.out.print("How much money should everyone start with? ");
    int startMoney = scan.nextInt();
    scan.nextLine();
    printBoardAndBet();
    
    initializePlayers(numPlayers, startMoney); // Initialize balances

    int rounds = 0;
    for(;;){
        rounds ++;
        for (int i = 1; i <= numPlayers; i++) {
            playerBetMap.put(i, new HashMap<>());
            playerBetAmount.put(i, 0);
    }
    for (int i = 1; i <= numPlayers; i++) {
        System.out.print("----------------\n What type of bet would player " + i + " like to place?\nEnter 0 to skip turn and 17 for the board/bet options: ");

        int betType = scan.nextInt(); scan.nextLine();
        if(betType == 0){
            System.out.println("Turn Skipped");
        }else{
            if(betType<1||betType>16){
                if(betType == 17){
                    printBoardAndBet();
                }else{
                    System.out.println("Enter a valid bet number.");
                }
                System.out.print("What type of bet would player " + i + " like to place?");
                betType = scan.nextInt(); scan.nextLine();
            }
            
            System.out.print("How much money are you betting? ");
            int betAmount = scan.nextInt(); scan.nextLine();
            typeOfBet(scan, betType, i, betAmount);
    }}
    System.out.println();
    betResult();

    System.out.println("\n--- Player Balances after Round " + rounds + " ---");

    playerBalances.entrySet().stream().sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed()) // sort descending by balance
    .forEach(entry -> {
        System.out.printf("Player %2d: $%,4d%n", entry.getKey(), entry.getValue());    });
    System.out.println("------------------------\n");
}}

public static void checkFunds(){
    
}
public static void printBoardAndBet(){

    System.out.println("(00)[3][6][9][12][15][18][21][24][27][30][33][36]");
    System.out.println("  X [2][5][8][11][14][17][20][23][26][29][32][35]");
    System.out.println("( 0)[1][4][7][10][13][16][19][22][25][28][31][34]");
    System.out.println("    [   1st 12  ][     2st 12   ][     3st 12   ]");
    System.out.println(
    "\n\nTypes of bets:\n" +
    "\t1:  Straight Bet\t9:Top Line\n" +
    "\t2:  Split Bet\t\t10: Low Bet\n" +
    "\t3:  Street Bet\t\t11: High Bet\n" +
    "\t4:  Line Bet\t\t12: Red/Black Bet\n" +
    "\t5:  Corner Bet\t\t13: Even/Odd Bet\n" +
    "\t6:  Double Street Bet\t14: Dozen Bet\n" +
    "\t7:  Basket Bet\t\t15: Column Bet\n" +
    "\t8:  First Four\t\t16: Snake Bet"
);
} 

private static void initializePlayers(int numPlayers, int startMoney) {
    for (int i = 1; i <= numPlayers; i++) {
        playerBalances.put(i, startMoney);
        playerBetAmount.put(i, 0);
        playerBetMap.put(i, new HashMap<>()); // Initialize bets HashMap
    }
}

public static void betResult() {
    Random random = new Random();
    int num = random.nextInt(38);  // Spin the wheel (numbers 0-38)
    String wheel;
    if(num == 37){
        wheel = "00";
    } else {
        wheel = Integer.toString(num);
    }

    System.out.println("The winning number is: " + wheel);
    
    // Check each player's bet
    for (int i = 1; i <= numPlayers; i++) {
        HashMap<Integer, String> playerBets = playerBetMap.get(i);  // Get player bets

        System.out.println(playerBetMap);

        // Check each bet type for the player
        for (Map.Entry<Integer, String> entry : playerBets.entrySet()) {
            int betType = entry.getKey();
            String betValue = entry.getValue();
            
            // Check for straight bet
            if (betType == 1) {
                if (betValue.equals(wheel)) {
                    System.out.println("Player " + i + " wins on a Straight Bet!");
                    playerBalances.put(i, playerBalances.get(i) + 36 * playerBetAmount.get(i));  // 35:1 payout for a straight bet
                } else {
                    System.out.println("Player " + i + " loses on a Straight Bet.");
                }
            }
            // Check for split bet
            else if (betType == 2) {
                String[] numbers = betValue.split(",");
                if (Arrays.asList(numbers).contains(wheel)) {
                    System.out.println("Player " + i + " wins on a Split Bet!");
                    playerBalances.put(i, playerBalances.get(i) + 18 * playerBetAmount.get(i));  // 17:1 payout for a split bet
                } else {
                    System.out.println("Player " + i + " loses on a Split Bet.");
                }
            }
            // Check for street bet
            else if (betType == 3) {
                String[] numbers = betValue.split(",");
                if (Arrays.asList(numbers).contains(wheel)) {
                    System.out.println("Player " + i + " wins on a Street Bet!");
                    playerBalances.put(i, playerBalances.get(i) + 12 * playerBetAmount.get(i));  // 11:1 payout for a street bet
                } else {
                    System.out.println("Player " + i + " loses on a Street Bet.");
                }
            }
            // Check for line bet
            else if (betType == 4) {
                String[] numbers = betValue.split(",");
                if (Arrays.asList(numbers).contains(wheel)) {
                    System.out.println("Player " + i + " wins on a Line Bet!");
                    playerBalances.put(i, playerBalances.get(i) + 6 * playerBetAmount.get(i));  // 5:1 payout for a line bet
                } else {
                    System.out.println("Player " + i + " loses on a Line Bet.");
                }
            }
            // Check for corner bet
            else if (betType == 5) {
                String[] numbers = betValue.split(",");
                if (Arrays.asList(numbers).contains(wheel)) {
                    System.out.println("Player " + i + " wins on a Corner Bet!");
                    playerBalances.put(i, playerBalances.get(i) + 9 * playerBetAmount.get(i));  // 8:1 payout for a corner bet
                } else {
                    System.out.println("Player " + i + " loses on a Corner Bet.");
                }
            }
            // Check for double street bet
            else if (betType == 6) {
                String[] numbers = betValue.split(",");
                if (Arrays.asList(numbers).contains(wheel)) {
                    System.out.println("Player " + i + " wins on a Double Street Bet!");
                    playerBalances.put(i, playerBalances.get(i) + 6 * playerBetAmount.get(i));  // 5:1 payout for a double street bet
                } else {
                    System.out.println("Player " + i + " loses on a Double Street Bet.");
                }
            }
            // Check for basket bet (00, 0, 1, 2, 3)
            else if (betType == 7) {
                String[] numbers = betValue.split(",");
                if (Arrays.asList(numbers).contains(wheel)) {
                    System.out.println("Player " + i + " wins on a Basket Bet!");
                    playerBalances.put(i, playerBalances.get(i) + 7 * playerBetAmount.get(i));  // 6:1 payout for a basket bet
                } else {
                    System.out.println("Player " + i + " loses on a Basket Bet.");
                }
            }
            // Check for first four bet (0, 1, 2, 3)
            else if (betType == 8) {
                String[] numbers = betValue.split(",");
                if (Arrays.asList(numbers).contains(wheel)) {
                    System.out.println("Player " + i + " wins on a First Four Bet!");
                    playerBalances.put(i, playerBalances.get(i) + 9 * playerBetAmount.get(i));  // 8:1 payout for a first four bet
                } else {
                    System.out.println("Player " + i + " loses on a First Four Bet.");
                }
            }
            // Check for top line bet (00, 0, 1, 2, 3)
            else if (betType == 9) {
                String[] numbers = betValue.split(",");
                if (Arrays.asList(numbers).contains(wheel)) {
                    System.out.println("Player " + i + " wins on a Top Line Bet!");
                    playerBalances.put(i, playerBalances.get(i) + 7 * playerBetAmount.get(i));  // 6:1 payout for a top line bet
                } else {
                    System.out.println("Player " + i + " loses on a Top Line Bet.");
                }
            }
            // Check for outside bets (Low/High, Red/Black, Even/Odd, etc.)
            else if (betType == 10 ) {
                String[] numbers = betValue.split(",");
                if (Arrays.asList(numbers).contains(wheel)) {
                    System.out.println("Player " + i + " wins on an Low Bet!");
                    playerBalances.put(i, playerBalances.get(i) + 3 * playerBetAmount.get(i));  // 2:1 payout for outside bets
                } else {
                    System.out.println("Player " + i + " loses on an Low Bet.");
                }
            }
            else if (betType == 11 ) {
                String[] numbers = betValue.split(",");
                if (Arrays.asList(numbers).contains(wheel)) {
                    System.out.println("Player " + i + " wins on an High Bet!");
                    playerBalances.put(i, playerBalances.get(i) + 3 * playerBetAmount.get(i));  // 2:1 payout for outside bets
                } else {
                    System.out.println("Player " + i + " loses on an High Bet.");
                }
            }
            else if (betType == 12 ) {
                String[] numbers = betValue.split(",");
                if (Arrays.asList(numbers).contains(wheel)) {
                    System.out.println("Player " + i + " wins on an Red/Black Bet!");
                    playerBalances.put(i, playerBalances.get(i) + 3 * playerBetAmount.get(i));  // 2:1 payout for outside bets
                } else {
                    System.out.println("Player " + i + " loses on an Red/Black Bet.");
                }
            }
            else if (betType == 13 ) {
                String[] numbers = betValue.split(",");
                if (Arrays.asList(numbers).contains(wheel)) {
                    System.out.println("Player " + i + " wins on an Even/Odd Bet!");
                    playerBalances.put(i, playerBalances.get(i) + 3 * playerBetAmount.get(i));  // 2:1 payout for outside bets
                } else {
                    System.out.println("Player " + i + " loses on an Even/Odd Bet.");
                }
            }
            else if (betType == 14 ) {
                String[] numbers = betValue.split(",");
                if (Arrays.asList(numbers).contains(wheel)) {
                    System.out.println("Player " + i + " wins on an Dozen Bet!");
                    playerBalances.put(i, playerBalances.get(i) + 3 * playerBetAmount.get(i));  // 2:1 payout for outside bets
                } else {
                    System.out.println("Player " + i + " loses on an Dozen Bet.");
                }
            }
            else if (betType == 15 ) {
                String[] numbers = betValue.split(",");
                if (Arrays.asList(numbers).contains(wheel)) {
                    System.out.println("Player " + i + " wins on an Column Bet!");
                    playerBalances.put(i, playerBalances.get(i) + 3 * playerBetAmount.get(i));  // 2:1 payout for outside bets
                } else {
                    System.out.println("Player " + i + " loses on an Column Bet.");
                }
            }
            // Check for snake bet (1, 5, 9, 12, 14, 16, 19, 23, 27, 30, 32, 34)
            else if (betType == 16) {
                String[] numbers = betValue.split(",");
                if (Arrays.asList(numbers).contains(wheel)) {
                    System.out.println("Player " + i + " wins on a Snake Bet!");
                    playerBalances.put(i, playerBalances.get(i) + 12 * playerBetAmount.get(i));  // 11:1 payout for a snake bet
                } else {
                    System.out.println("Player " + i + " loses on a Snake Bet.");
                }
            }
        }
    }
}
private static void typeOfBet(Scanner scan, int betType, int playerNumber, int betAmount) {
    
    int[] streetOptions = {1, 4, 7, 10, 13, 16, 19, 22, 25, 28, 31, 34};

    // Ensure the player has enough funds
    Integer balance = playerBalances.get(playerNumber);
    if (balance == null || betAmount > balance) {
        System.out.println("Insufficient funds! Turn skipped for player " + playerNumber);
        return;
    }
    playerBalances.put(playerNumber, balance - betAmount);
    int num1, num2;
    HashMap<Integer, String> playerBets = playerBetMap.get(playerNumber); // Already initialized

    playerBetAmount.put(playerNumber, betAmount);

    switch (betType) {
        case 1: // Straight
            System.out.println("What number? Enter 37 for 00 ");
            num1 = scan.nextInt(); scan.nextLine();
            while (!(num1 >= 0 && num1 <= 37)) {
                System.out.println("Invalid Bet. Turn skipped for player " + playerNumber);
            } 
            playerBets.put(betType, String.valueOf(num1));
            System.out.println("Valid Bet.");
            break;

        case 2: // Split
            System.out.println("Enter first number: ");
            num1 = scan.nextInt(); scan.nextLine();
            System.out.println("Enter second number: ");
            num2 = scan.nextInt(); scan.nextLine();

            if ((num1 >= 0 && num1 <= 36) && (num2 >= 0 && num2 <= 36) &&
                    (Math.abs(num1 - num2) == 1 || Math.abs(num1 - num2) == 3)) {
                playerBets.put(betType, num1 + "," + num2);
                System.out.println("Valid Bet.");
            } else {
                System.out.println("Invalid Bet. Turn skipped for player " + playerNumber);
            }
            break;

        case 3: // Street
            System.out.println("Enter the smallest number in the row: ");
            num1 = scan.nextInt(); scan.nextLine();

            boolean validStreet = false;
            for (int num : streetOptions) {
                if (num1 == num) {
                    validStreet = true;
                    break;
                }
            }
            if (validStreet) {
                playerBets.put(betType, num1 + "," + (num1 + 1) + "," + (num1 + 2));
                System.out.println("Valid Bet.");
            } else {
                System.out.println("Invalid Bet. Turn skipped for player " + playerNumber);
            }
            break;

        case 4: // Line Bet
            System.out.println("Enter the starting number of the line bet: ");
            num1 = scan.nextInt(); scan.nextLine();
            if (num1 == 1 ||num1 == 4 ||num1 == 7 ||num1 == 10 ||num1 == 13 || num1 == 13 ||num1 == 16 ||num1 == 19 ||num1 == 22 ||num1 == 25 || num1 == 28 ||num1 == 31 ||num1 == 34) {
                playerBets.put(betType, num1 + "," + (num1 + 1) + "," + (num1 + 2) + "," + (num1 + 3) + "," + (num1 + 4) + "," + (num1 + 5));
                System.out.println("Valid Bet.");
            } else {
                System.out.println("Invalid Bet. Turn skipped for player " + playerNumber);
            }
            break;

        case 5: // Corner
            System.out.println("Enter top-left number of the square: ");
            num1 = scan.nextInt(); scan.nextLine();
            if (num1 >= 1 && num1 <= 32 && num1 % 3 != 0) {
                playerBets.put(betType, num1 + "," + (num1 + 1) + "," + (num1 + 3) + "," + (num1 + 4));
                System.out.println("Valid Bet.");
            } else {
                System.out.println("Invalid Bet. Turn skipped for player " + playerNumber);
            }
            break;
            case 6: // Double Street (Six numbers)
            System.out.println("Enter the smallest number of the first row: ");
            num1 = scan.nextInt(); scan.nextLine();
            boolean validDoubleStreet = false;
            for (int num : streetOptions) {
                if (num1 == num) {
                    validDoubleStreet = true;
                    break;
                }
            }

            if (validDoubleStreet) {
                playerBets.put(betType, num1 + "," + (num1 + 1) + "," + (num1 + 2) + "," +
                                         (num1 + 3) + "," + (num1 + 4) + "," + (num1 + 5));
                System.out.println("Valid Bet.");
            } else {
                System.out.println("Invalid Bet. Turn skipped for player " + playerNumber);
            }
            break;

        case 7: // Basket (00, 0, 1, 2, 3)
            playerBets.put(betType, "0,1,2,3,37"); // Assuming 37 represents 00
            System.out.println("Valid Bet.");
            break;

        case 8: // First Four (0, 1, 2, 3)
            playerBets.put(betType, "0,1,2,3");
            System.out.println("Valid Bet.");
            break;

        case 9: // Top Line (00, 0, 1, 2, 3)
            playerBets.put(betType, "0,1,2,3,37");
            System.out.println("Valid Bet.");
            break;

        // Outside Bets
        case 10: // Low (1-18)
            playerBets.put(betType, "1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18");
            System.out.println("Valid Bet.");
            break;

        case 11: // High (19-36)
            playerBets.put(betType, "19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36");
            System.out.println("Valid Bet.");
            break;

        case 12: // Red or Black
            System.out.println("Red or Black? (r/b)");
            char color = scan.next().charAt(0);
            if (color == 'r' ) {
                playerBets.put(betType, "32,19,21,25,34,27,36,30,23,5,16,1,14,9,18,7,12,3");
                System.out.println("Valid Bet.");
            } else {
                if(color == 'b'){
                    playerBets.put(betType, "15,4,2,17,6,13,11,8,10,24,33,20,31,22,29,28,35,26");
                }else{  
                System.out.println("Invalid Bet. Turn skipped for player " + playerNumber);
                }
            }
            break;

        case 13: // Even or Odd
            System.out.println("Even or Odd? (e/o)");
            char oddOrEven = scan.next().charAt(0);
            if (oddOrEven == 'e' ) {
                playerBets.put(betType, "2,4,6,8,10,12,14,16,18,20,22,24,26,28,30,32,34,36");
                System.out.println("Valid Bet.");
            }else{
                if(oddOrEven =='o'){
                    playerBets.put(betType, "1,3,5,7,9,11,13,15,17,19,21,23,25,27,29,31,33,35");

                }else{
                System.out.println("Invalid Bet. Turn skipped for player " + playerNumber);
            }
            break;
        }

        case 14: // Dozen
            System.out.println("Choose Dozen: 1 (1-12), 2 (13-24), 3 (25-36)");
            int dozen = scan.nextInt(); scan.nextLine();
            if (dozen >= 1 && dozen <= 3) {
                if(dozen == 1){playerBets.put(betType, "1,2,3,4,5,6,7,8,9,10,11,12");}
                if(dozen == 2){playerBets.put(betType, "13,14,15,16,17,18,19,20,21,22,23,24");}
                if(dozen == 3){playerBets.put(betType, "25,26,27,28,29,30,31,32,33,34,35,36");}

                System.out.println("Valid Bet.");
            } else {
                System.out.println("Invalid Bet. Turn skipped for player " + playerNumber);
            }
            break;

        case 15: // Column Bet
            System.out.println("Choose Column: 1, 2, or 3");
            int column = scan.nextInt(); scan.nextLine();
            if (column >= 1 && column <= 3) {
                if(column ==1){playerBets.put(betType, "1,4,7,10,13,16,19,22,25,28,31,34");}
                if(column ==2){playerBets.put(betType, "2,5,8,11,14,17,20,23,26,29,32,35");}
                if(column ==3){playerBets.put(betType, "3,6,9,12,15,18,21,24,27,30,33,36");}

                System.out.println("Valid Bet.");
            } else {
                System.out.println("Invalid Bet. Turn skipped for player " + playerNumber);
            }
            break;

        case 16: // Snake Bet
            playerBets.put(betType, "1,5,9,12,14,16,19,23,27,30,32,34");
            System.out.println("Valid Bet.");
            break;

        default:
            System.out.println("Invalid bet type.");
            return;
    }
    
    playerBetMap.put(playerNumber, playerBets);
    System.out.println("Turn Complete");
}
 public static void FortuneStyle(Scanner scan) {
     Random random = new Random();
     
     System.out.print("Pick a random number: ");
     int userNumber = scan.nextInt();
     scan.nextLine(); // Consume leftover newline
     
     int isOdd = userNumber % 2;
     int higherDeath = random.nextInt(2); // Random 0 or 1
 
     System.out.print("Choose a color: Red(1), Yellow(2), Blue(3), or Purple(4) : ");
     int choice = scan.nextInt();
     scan.nextLine(); // Consume leftover newline
 
     int isDead = random.nextInt(4) + 1; // Randomly select 1 to 4
 
     if (isDead == choice) {
         System.out.println("YOU ARE DEAD!");
     } else {
         if (isOdd == higherDeath) {
             System.out.print("Choose a shape: Square(1) or Circle(2) : ");
             int shape = scan.nextInt();
             scan.nextLine(); // Consume newline
             int shapeDeath = random.nextInt(2) + 1; // Randomly select 1 or 2
 
             if (shapeDeath == shape) {
                 System.out.println("YOU ARE DEAD!");
             } else {
                 System.out.println("Still Alive!");
             }
         } else {
             System.out.print("Choose a shape: Square(1), Circle(2), Triangle(3), or Rhombus(4) : ");
             int shape = scan.nextInt();
             scan.nextLine(); // Consume newline
             int shapeDeath = random.nextInt(4) + 1; // Randomly select 1 to 4
 
             if (shapeDeath == shape) {
                 System.out.println("YOU ARE DEAD!");
             } else {
                 System.out.println("Still Alive!");
            }
        }     
    }
}
 public static void Multiplayer(Scanner scan) {
     Random random = new Random();
 
     String chance6 = "000001";
     String chance5 = "00001";
     String chance4 = "0001";
     String chance3 = "001";
     String chance2 = "01";
 
     System.out.print("How many people are playing? ");
     
     int players = scan.nextInt() + 1;
     scan.nextLine(); 
     ArrayList<Integer> deadPlayers = new ArrayList<>();
 
     System.out.println("Chance of death: 1 of 6.");
     System.out.println();
     for (int i = 1; i < players; i++) {
         System.out.println("Start round one for player " + i + " ? ");
         cont = scan.nextLine();
         System.out.println("Player " + i + " : Spinning...");
         char isDead = chance6.charAt(random.nextInt(chance6.length()));
 
         if (isDead == '1') { 
             System.out.println("Player " + i + " is dead. Moving on.");
             deadPlayers.add(i);
         } else {
             System.out.println("Player " + i + " is still alive. Moving on.");
         }
     }
     System.out.println("\nChance of death: 1 of 5.\n");

     for (int i = 1; i < players; i++) {
         if (deadPlayers.contains(i)){
 
         }else{
 
         System.out.println("Start round two for player " + i + " ? ");
         cont = scan.nextLine();
         System.out.println("Player " + i + " : Spinning...");
         char isDead = chance5.charAt(random.nextInt(chance5.length()));
 
         if (isDead == '1') { 
             System.out.println("Player " + i + " is dead. Moving on.");
             deadPlayers.add(i);
         } else {
             System.out.println("Player " + i + " is still alive. Moving on.");
         }}}
         System.out.println();
         System.out.println("Chance of death: 1 of 4.");
         System.out.println();
 
         for (int i = 1; i < players; i++) {
             if (deadPlayers.contains(i)){
     
             }else{
     
             System.out.println("Start round three for player " + i + " ? ");
             cont = scan.nextLine();
             System.out.println("Player " + i + " : Spinning...");
             char isDead = chance4.charAt(random.nextInt(chance4.length()));
     
             if (isDead == '1') { 
                 System.out.println("Player " + i + " is dead. Moving on.");
                 deadPlayers.add(i);
             } else {
                 System.out.println("Player " + i + " is still alive. Moving on.");
             }}}
             System.out.println();
             System.out.println("Chance of death: 1 of 3.");
             System.out.println();
 
             for (int i = 1; i < players; i++) {
                 if (deadPlayers.contains(i)){
         
                 }else{
         
                 System.out.println("Start round four for player " + i + " ? ");
                 cont = scan.nextLine();
                 System.out.println("Player " + i + " : Spinning...");
                 char isDead = chance3.charAt(random.nextInt(chance3.length()));
         
                 if (isDead == '1') { 
                     System.out.println("Player " + i + " is dead. Moving on.");
                     deadPlayers.add(i);
                 } else {
                     System.out.println("Player " + i + " is still alive. Moving on.");
                 }}}
                 System.out.println();
                 System.out.println("Chance of death: 1 of 2.");
                 System.out.println();
 
                 for (int i = 1; i < players; i++) {
                     if (deadPlayers.contains(i)){
             
                     }else{
             
                     System.out.println("Start round five for player " + i + " ? ");
                     cont = scan.nextLine();
                     System.out.println("Player " + i + " : Spinning...");
                     char isDead = chance2.charAt(random.nextInt(chance2.length()));
             
                     if (isDead == '1') { 
                         System.out.println("Player " + i + " is dead. Moving on.");
                         deadPlayers.add(i);
                     } else {
                         System.out.println("Player " + i + " is still alive. Moving on.");
                     }}}
 
                 System.out.println();
                 System.out.println("Chance of death: 1 of 1.");
                 System.out.println();
     
                 for (int i = 1; i < players; i++) {
                     
                     if (deadPlayers.contains(i)){
                         System.out.println("Player "+i+" is dead. ");
                     }else{
                 
                     System.out.println("Start round six for player " + i + " ? ");
                     cont = scan.nextLine();
                     System.out.println("Player " + i + " : Spinning...");
                     int isDead = random.nextInt(100);
                 
                     if (isDead == '1') { 
                         System.out.println("Player " + i + " is dead. Moving on.");
                         deadPlayers.add(i);
                     } else {
                         System.out.println("GUN MALFUNCTIONED! Player " + i + " is still alive. CONGRATS!");
                 }}}
 
     }
     public static void Classic(Scanner scan){
        Random random = new Random();

        System.out.print("\fSpin the Roulette Wheel? (y/n)  ");
        String responce = scan.nextLine();

        String chance6 = "000001";
        String chance5 = "00001";
        String chance4 = "0001";
        String chance3 = "001";
        String chance2 = "01";

        char isDead = 0;
        if (responce.equals("n")){
            System.out.println("You're such a loser. Take some risks and go kys!");
        }
        if (responce.equals("y")){
            System.out.println("Chance of death: 1 of 6");
            System.out.println("Spinning...");
            System.out.println("FIRE!");

            isDead = chance6.charAt(random.nextInt(chance6.length()));

                if(isDead == '1'){
                    System.out.println("YOU ARE DEAD!!!");
                }else{
                    System.out.print("Still alive! Spin again?  ");
                    responce = scan.nextLine();
                    if (responce.equals("n")){
                        System.out.println("You're such a loser. Take some risks and go kys!");
                    }
                    if (responce.equals("y")){
                        System.out.println("Chance of death: 1 of 5");
                        System.out.println("Spinning...");
                        System.out.println("FIRE!");

                        isDead = chance5.charAt(random.nextInt(chance5.length()));
                        if(isDead == '1'){
                            System.out.println("YOU ARE DEAD!!!");
                        }else{
                            System.out.print("Still alive! Spin again?  ");
                            responce = scan.nextLine();
                            if (responce.equals("n")){
                                System.out.println("You're such a loser. Take some risks and go kys!");
                            }
                            if (responce.equals("y")){
                            System.out.println("Chance of death: 1 of 4");
                            System.out.println("Spinning...");
                            System.out.println("FIRE!");

                            isDead = chance4.charAt(random.nextInt(chance4.length()));
                            if(isDead == '1'){
                                System.out.println("YOU ARE DEAD!!!");
                        }else{
                            System.out.print("Still alive! Spin again?  ");
                            responce = scan.nextLine();
                            if (responce.equals("n")){
                                System.out.println("You're such a loser. Take some risks and go kys!");
                            }
                            if (responce.equals("y")){
                                System.out.println("Chance of death: 1 of 3");
                                System.out.println("Spinning...");
                                System.out.println("FIRE!");

                                isDead = chance3.charAt(random.nextInt(chance3.length()));
                                if(isDead == '1'){
                                    System.out.println("YOU ARE DEAD!!!");
                                }else{
                                
                                System.out.print("Still alive! Spin again?  ");
                                responce = scan.nextLine();
                                if (responce.equals("n")){
                                    System.out.println("You're such a loser. Take some risks and go kys!");
                                }

                                if (responce.equals("y")){
                                System.out.println("Chance of death: 1 of 2");
                                System.out.println("Spinning...");
                                System.out.println("FIRE!");

                                isDead = chance2.charAt(random.nextInt(chance2.length()));

                                if(isDead == '1'){
                                    System.out.println("YOU ARE DEAD!!!");
                                }else{
                                    System.out.println("Still alive! You are one of the most luckiest people alive!");
                                    System.out.print("If you spin again, you will die for sure. Spin again?  ");
                                    responce = scan.nextLine();
                                    if (responce.equals("n")){
                                        System.out.println("You're such a loser. Take some risks and go kys!");
                                    }
                                    if(responce.equals("y")){
                                        System.out.println("Wow! You really do want to die!");
                                        int lastChance = random.nextInt(500);
                                        if(lastChance == 1){
                                            System.out.println("GUN MALFUNCTIONED! You are STILL ALIVE! ");
                                            System.out.println("This is was a 1/500 chance this happens!");
                                            System.out.println("If you can guess the passcode, you will get a special message. Guess Passcode:");
                                            String userGuess = scan.nextLine();
                                            if(userGuess.equalsIgnoreCase("popcorn")){
                                                System.out.println("You guessed right!");
                                                System.out.println("The secret message is....");
                                                scan.nextLine();
                                                scan.nextLine();
                                                scan.nextLine();
                                                scan.nextLine();
                                                scan.nextLine();
                                                System.out.println("Cat boy likes to run!");

                                            }else{
                                                System.out.println("You were wrong, sorry.");
                                            }
                                         
                                        }else{
                                            System.out.println("YOU ARE DEAD!!!");
                                        }
}}}}}}}}}}}}}