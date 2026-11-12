package Roulette.RouletteSplit;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class RussianRouletteMulti {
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

        String cont = "";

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

        String[] chances = {chance5, chance4, chance3, chance2};
        for (String chance : chances) {
            System.out.println();
            System.out.println("Next round. Chance of death changes.");
            for (int i = 1; i < players; i++) {
                if (deadPlayers.contains(i)) continue;
                System.out.println("Start next round for player " + i + " ? ");
                cont = scan.nextLine();
                System.out.println("Player " + i + " : Spinning...");
                char isDead = chance.charAt(random.nextInt(chance.length()));
                if (isDead == '1') {
                    System.out.println("Player " + i + " is dead. Moving on.");
                    deadPlayers.add(i);
                } else {
                    System.out.println("Player " + i + " is still alive. Moving on.");
                }
            }
        }

        // Final guaranteed round (1 of 1) with tiny malfunction chance
        System.out.println();
        System.out.println("Chance of death: 1 of 1.");
        for (int i = 1; i < players; i++) {
            if (deadPlayers.contains(i)) {
                System.out.println("Player " + i + " is dead. ");
                continue;
            }
            System.out.println("Start final round for player " + i + " ? ");
            cont = scan.nextLine();
            System.out.println("Player " + i + " : Spinning...");
            int isDeadInt = random.nextInt(100);
            if (isDeadInt == 1) {
                System.out.println("Player " + i + " is dead. Moving on.");
                deadPlayers.add(i);
            } else {
                System.out.println("GUN MALFUNCTIONED! Player " + i + " is still alive. CONGRATS!");
            }
        }
        System.out.println(cont);
    }
}