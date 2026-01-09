package Roulette.RouletteSplit;

import java.util.Random;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

public class AmericanRoulette {
    static HashMap<Integer, Integer> playerBalances = new HashMap<>();
    static HashMap<Integer, Integer> playerBetAmount = new HashMap<>();
    static int numPlayers;
    private static HashMap<Integer, HashMap<Integer, String>> playerBetMap = new HashMap<>();

    public static void BettingRoulette(Scanner scan) {
        System.out.print("WELCOME TO LAS VEGAS!/nEnter number of players: ");
        numPlayers = scan.nextInt();
        scan.nextLine(); // Consume newline

        System.out.print("How much money should everyone start with? ");
        int startMoney = scan.nextInt();
        scan.nextLine();
        printBoardAndBet();

        initializePlayers(numPlayers, startMoney); // Initialize balances

        int rounds = 0;
        do{
            rounds++;
            // clear bets for round
            for (int i = 1; i <= numPlayers; i++) {
                playerBetMap.put(i, new HashMap<>());
                playerBetAmount.put(i, 0);
            }
            
            for (int i = 1; i <= numPlayers; i++) {
                 if (playerBalances.getOrDefault(i, 0) <= 0) {
                    System.out.println("Player " + i + " is bankrupt. Skipping their turn.");
                    continue;
                }
                System.out.print("----------------\nWhat type of bet would player " + i + " like to place?\nEnter 0 to skip turn and 17 for the board/bet options: ");

                int betType = scan.nextInt();
                scan.nextLine();
                if (betType == 0) {
                    System.out.println("Turn Skipped");
                    continue;
                } else {
                    if (betType < 1 || betType > 16) {
                        if (betType == 17) {
                            printBoardAndBet();
                        } else {
                            System.out.println("Enter a valid bet number.");
                        }
                        System.out.print("What type of bet would player " + i + " like to place?");
                        betType = scan.nextInt();
                        scan.nextLine();
                    }

                    System.out.print("How much money are you betting? Enter \"cash\" to cash out: ");
                    String responce = scan.nextLine();
                    if(responce.compareToIgnoreCase("cash")==0){
                        Cashout(scan, i, startMoney);
                    }else{
                    int betAmount = Integer.parseInt(responce);
                    typeOfBet(scan, betType, i, betAmount);
                    }
                }
            }
            System.out.println();
            betResult();

            System.out.println("\n--- Player Balances after Round " + rounds + " ---");

            playerBalances.entrySet().stream().sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed()) // sort descending by balance
                    .forEach(entry -> {
                        System.out.printf("Player %2d: $%,8d%n", entry.getKey(), entry.getValue());
                    });
            System.out.println("------------------------\n");
        }while(playerBalances.values().stream().anyMatch(b -> b > 0));
        System.out.println("Everyone has gone backrupt!");
    }

    private static void Cashout(Scanner scan, int playerNumber, int startMoney) {
    int currentBalance = playerBalances.get(playerNumber);
    int profit = currentBalance - startMoney;

System.out.println("Are you sure you want to cashout? You have $" + currentBalance + " currently in your balance.");
    String userAnswer = scan.nextLine();

    if (userAnswer.equalsIgnoreCase("yes")) {
        if(profit<0){
            System.out.println("You cashed out with $" + currentBalance + " and lost $" + profit*-1 + ".");
        }else{
        System.out.println("You cashed out with $" + currentBalance + " and made $" + profit + ".");
        }
    }
}

    private static void initializePlayers(int numPlayersLocal, int startMoney) {
        for (int i = 1; i <= numPlayersLocal; i++) {
            playerBalances.put(i, startMoney);
            playerBetAmount.put(i, 0);
            playerBetMap.put(i, new HashMap<>()); // Initialize bets HashMap
        }
    }

    public static void betResult() {
        Random random = new Random();
        int num = random.nextInt(38); // 0..37 where 37=00
        String wheel;
        if (num == 37) {
            wheel = "00";
        } else {
            wheel = Integer.toString(num);
        }

        System.out.println("The winning number is: " + wheel);

        // Check each player's bet
        for (int i = 1; i <= numPlayers; i++) {
            HashMap<Integer, String> playerBets = playerBetMap.get(i); // Get player bets
            if (playerBets == null || playerBets.isEmpty()) continue;

            // Check each bet type for the player
            for (Map.Entry<Integer, String> entry : playerBets.entrySet()) {
                int betType = entry.getKey();
                String betValue = entry.getValue();
                int stake = playerBetAmount.getOrDefault(i, 0);

                // Helper check
                java.util.List<String> numbers = Arrays.asList(betValue.split(","));

                // Straight
                if (betType == 1) {
                    if (betValue.equals(wheel) || (wheel.equals("00") && betValue.equals("37"))) {
                        System.out.println("Player " + i + " wins on a Straight Bet!");
                        playerBalances.put(i, playerBalances.get(i) + 36 * stake);
                    } else {
                        System.out.println("Player " + i + " loses on a Straight Bet.");
                    }
                }
                // Split
                else if (betType == 2) {
                    if (numbers.contains(wheel) || (wheel.equals("00") && numbers.contains("37"))) {
                        System.out.println("Player " + i + " wins on a Split Bet!");
                        playerBalances.put(i, playerBalances.get(i) + 18 * stake);
                    } else {
                        System.out.println("Player " + i + " loses on a Split Bet.");
                    }
                }
                // Street
                else if (betType == 3) {
                    if (numbers.contains(wheel)) {
                        System.out.println("Player " + i + " wins on a Street Bet!");
                        playerBalances.put(i, playerBalances.get(i) + 12 * stake);
                    } else {
                        System.out.println("Player " + i + " loses on a Street Bet.");
                    }
                }
                // Line
                else if (betType == 4) {
                    if (numbers.contains(wheel)) {
                        System.out.println("Player " + i + " wins on a Line Bet!");
                        playerBalances.put(i, playerBalances.get(i) + 6 * stake);
                    } else {
                        System.out.println("Player " + i + " loses on a Line Bet.");
                    }
                }
                // Corner
                else if (betType == 5) {
                    if (numbers.contains(wheel)) {
                        System.out.println("Player " + i + " wins on a Corner Bet!");
                        playerBalances.put(i, playerBalances.get(i) + 9 * stake);
                    } else {
                        System.out.println("Player " + i + " loses on a Corner Bet.");
                    }
                }
                // Double Street
                else if (betType == 6) {
                    if (numbers.contains(wheel)) {
                        System.out.println("Player " + i + " wins on a Double Street Bet!");
                        playerBalances.put(i, playerBalances.get(i) + 6 * stake);
                    } else {
                        System.out.println("Player " + i + " loses on a Double Street Bet.");
                    }
                }
                // Basket
                else if (betType == 7) {
                    if (numbers.contains(wheel) || (wheel.equals("00") && numbers.contains("37"))) {
                        System.out.println("Player " + i + " wins on a Basket Bet!");
                        playerBalances.put(i, playerBalances.get(i) + 7 * stake);
                    } else {
                        System.out.println("Player " + i + " loses on a Basket Bet.");
                    }
                }
                // First Four
                else if (betType == 8) {
                    if (numbers.contains(wheel)) {
                        System.out.println("Player " + i + " wins on a First Four Bet!");
                        playerBalances.put(i, playerBalances.get(i) + 9 * stake);
                    } else {
                        System.out.println("Player " + i + " loses on a First Four Bet.");
                    }
                }
                // Top Line
                else if (betType == 9) {
                    if (numbers.contains(wheel) || (wheel.equals("00") && numbers.contains("37"))) {
                        System.out.println("Player " + i + " wins on a Top Line Bet!");
                        playerBalances.put(i, playerBalances.get(i) + 7 * stake);
                    } else {
                        System.out.println("Player " + i + " loses on a Top Line Bet.");
                    }
                }
                // Outside bets: Low (10), High (11), Red/Black (12), Even/Odd (13), Dozen (14), Column (15)
                else if (betType >= 10 && betType <= 15) {
                    if (numbers.contains(wheel)) {
                        String name = switch (betType) {
                            case 10 -> "Low";
                            case 11 -> "High";
                            case 12 -> "Red/Black";
                            case 13 -> "Even/Odd";
                            case 14 -> "Dozen";
                            case 15 -> "Column";
                            default -> "Outside";
                        };
                        System.out.println("Player " + i + " wins on an " + name + " Bet!");
                        // Outside bets pay 1:1, so return stake + win = 2 * stake
                        playerBalances.put(i, playerBalances.get(i) + 2 * stake);
                    } else {
                        System.out.println("Player " + i + " loses on an Outside Bet.");
                    }
                }
                // Snake
                else if (betType == 16) {
                    if (numbers.contains(wheel)) {
                        System.out.println("Player " + i + " wins on a Snake Bet!");
                        playerBalances.put(i, playerBalances.get(i) + 12 * stake);
                    } else {
                        System.out.println("Player " + i + " loses on a Snake Bet.");
                    }
                }
            }
        }
    }

    private static void printBoardAndBet() {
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
                num1 = scan.nextInt();
                scan.nextLine();
                if (num1 >= 0 && num1 <= 37) {
                    playerBets.put(betType, String.valueOf(num1));
                    System.out.println("Valid Bet.");
                } else {
                    System.out.println("Invalid Bet. Turn skipped for player " + playerNumber);
                }
                break;

            case 2: // Split
                System.out.println("Enter first number: ");
                num1 = scan.nextInt();
                scan.nextLine();
                System.out.println("Enter second number: ");
                num2 = scan.nextInt();
                scan.nextLine();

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
                num1 = scan.nextInt();
                scan.nextLine();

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
                num1 = scan.nextInt();
                scan.nextLine();
                if (num1 == 1 || num1 == 4 || num1 == 7 || num1 == 10 || num1 == 13 || num1 == 16 || num1 == 19 || num1 == 22 || num1 == 25 || num1 == 28 || num1 == 31 || num1 == 34) {
                    playerBets.put(betType, num1 + "," + (num1 + 1) + "," + (num1 + 2) + "," + (num1 + 3) + "," + (num1 + 4) + "," + (num1 + 5));
                    System.out.println("Valid Bet.");
                } else {
                    System.out.println("Invalid Bet. Turn skipped for player " + playerNumber);
                }
                break;

            case 5: // Corner
                System.out.println("Enter top-left number of the square: ");
                num1 = scan.nextInt();
                scan.nextLine();
                if (num1 >= 1 && num1 <= 32 && num1 % 3 != 0) {
                    playerBets.put(betType, num1 + "," + (num1 + 1) + "," + (num1 + 3) + "," + (num1 + 4));
                    System.out.println("Valid Bet.");
                } else {
                    System.out.println("Invalid Bet. Turn skipped for player " + playerNumber);
                }
                break;

            case 6: // Double Street (Six numbers)
                System.out.println("Enter the smallest number of the first row: ");
                num1 = scan.nextInt();
                scan.nextLine();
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
                scan.nextLine();
                if (color == 'r' ) {
                    playerBets.put(betType, "32,19,21,25,34,27,36,30,23,5,16,1,14,9,18,7,12,3");
                    System.out.println("Valid Bet.");
                } else if (color == 'b'){
                    playerBets.put(betType, "15,4,2,17,6,13,11,8,10,24,33,20,31,22,29,28,35,26");
                    System.out.println("Valid Bet.");
                } else {
                    System.out.println("Invalid Bet. Turn skipped for player " + playerNumber);
                }
                break;

            case 13: // Even or Odd
                System.out.println("Even or Odd? (e/o)");
                char oddOrEvenChoice = scan.next().charAt(0);
                scan.nextLine();
                if (oddOrEvenChoice == 'e' ) {
                    playerBets.put(betType, "2,4,6,8,10,12,14,16,18,20,22,24,26,28,30,32,34,36");
                    System.out.println("Valid Bet.");
                } else if (oddOrEvenChoice == 'o'){
                    playerBets.put(betType, "1,3,5,7,9,11,13,15,17,19,21,23,25,27,29,31,33,35");
                    System.out.println("Valid Bet.");
                } else {
                    System.out.println("Invalid Bet. Turn skipped for player " + playerNumber);
                }
                break;

            case 14: // Dozen
                System.out.println("Choose Dozen: 1 (1-12), 2 (13-24), 3 (25-36)");
                int dozen = scan.nextInt();
                scan.nextLine();
                if (dozen >= 1 && dozen <= 3) {
                    if (dozen == 1) {
                        playerBets.put(betType, "1,2,3,4,5,6,7,8,9,10,11,12");
                    } else if (dozen == 2) {
                        playerBets.put(betType, "13,14,15,16,17,18,19,20,21,22,23,24");
                    } else {
                        playerBets.put(betType, "25,26,27,28,29,30,31,32,33,34,35,36");
                    }

                    System.out.println("Valid Bet.");
                } else {
                    System.out.println("Invalid Bet. Turn skipped for player " + playerNumber);
                }
                break;

            case 15: // Column Bet
                System.out.println("Choose Column: 1, 2, or 3");
                int column = scan.nextInt();
                scan.nextLine();
                if (column >= 1 && column <= 3) {
                    if (column == 1) {
                        playerBets.put(betType, "1,4,7,10,13,16,19,22,25,28,31,34");
                    } else if (column == 2) {
                        playerBets.put(betType, "2,5,8,11,14,17,20,23,26,29,32,35");
                    } else {
                        playerBets.put(betType, "3,6,9,12,15,18,21,24,27,30,33,36");
                    }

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
}