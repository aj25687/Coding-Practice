package Roulette.RouletteSplit;

import java.util.Random;
import java.util.Scanner;

public class RussianRouletteSingle {
    public static void Classic(Scanner scan) {
        Random random = new Random();

        System.out.print("\fSpin the Roulette Wheel? (y/n)  ");
        String response = scan.nextLine();

        String chance6 = "000001";
        String chance5 = "00001";
        String chance4 = "0001";
        String chance3 = "001";
        String chance2 = "01";

        char isDead = 0;
        if (response.equalsIgnoreCase("n")) {
            System.out.println("You're such a loser. Take some risks and go kys!");
            return;
        }
        if (response.equalsIgnoreCase("y")) {
            System.out.println("Chance of death: 1 of 6");
            System.out.println("Spinning...");
            System.out.println("FIRE!");

            isDead = chance6.charAt(random.nextInt(chance6.length()));

            if (isDead == '1') {
                System.out.println("YOU ARE DEAD!!!");
                return;
            }

            // Repeated rounds simplified into loop
            String[] chances = {chance5, chance4, chance3, chance2};
            for (String chance : chances) {
                System.out.print("Still alive! Spin again?  ");
                response = scan.nextLine();
                if (response.equalsIgnoreCase("n")) {
                    System.out.println("You're such a loser. Take some risks and go kys!");
                    return;
                }
                System.out.println("Spinning...");
                System.out.println("FIRE!");
                isDead = chance.charAt(random.nextInt(chance.length()));
                if (isDead == '1') {
                    System.out.println("YOU ARE DEAD!!!");
                    return;
                }
            }

            // Final risky spin
            System.out.println("Still alive! You are one of the most luckiest people alive!");
            System.out.print("If you spin again, you will die for sure. Spin again?  ");
            response = scan.nextLine();
            if (response.equalsIgnoreCase("n")) {
                System.out.println("You're such a loser. Take some risks and go kys!");
                return;
            }
            System.out.println("Wow! You really do want to die!");
            int lastChance = random.nextInt(500);
            if (lastChance == 1) {
                System.out.println("GUN MALFUNCTIONED! You are STILL ALIVE! ");
                System.out.println("This was a 1/500 chance this happens!");
                System.out.println("If you can guess the passcode, you will get a special message. Guess Passcode:");
                String userGuess = scan.nextLine();
                if (userGuess.equalsIgnoreCase("popcorn")) {
                    System.out.println("You guessed right!");
                    System.out.println("The secret message is....");
                    // keep some pauses visually
                    for (int i = 0; i < 5; i++) scan.nextLine();
                    System.out.println("Cat boy likes to run!");
                } else {
                    System.out.println("You were wrong, sorry.");
                }
            } else {
                System.out.println("YOU ARE DEAD!!!");
            }
        }
    }
}