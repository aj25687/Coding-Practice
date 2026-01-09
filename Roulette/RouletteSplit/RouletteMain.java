package Roulette.RouletteSplit;

public class RouletteMain {
    public static void main(String[] args) {
        java.util.Scanner scan = new java.util.Scanner(System.in);
        int userChoice;

        System.out.println("\fRoulette Options: \nClassic Russian Roulette: 1\nFortune-Style: 2\nMultiplayer Russian Roulette: 3\nCasino(American)-Style Roulette: 4\n0: Exit");
        for (;;) {
            System.out.print("What will you choose? ");
            if (!scan.hasNextInt()) {
                String s = scan.next();
                System.out.println("Please enter a number. You entered: " + s);
                continue;
            }
            userChoice = scan.nextInt();
            scan.nextLine();
            System.out.println();

            switch (userChoice) {
                case 0:
                    System.out.println("Exiting. Goodbye.");
                    scan.close();
                    return;
                case 1:
                    RussianRouletteSingle.Classic(scan);
                    break;
                case 2:
                    FortuneRoulette.FortuneStyle(scan);
                    break;
                case 3:
                    RussianRouletteMulti.Multiplayer(scan);
                    break;
                case 4:
                    AmericanRoulette.BettingRoulette(scan);
                    break;
                default:
                    System.out.println("Invalid choice. Try again...");
            }
        }
    }
}

