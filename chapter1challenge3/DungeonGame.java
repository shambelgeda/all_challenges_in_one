import java.util.Random;
import java.util.Scanner;

public class DungeonGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        int health = 100; // Player starting health

        System.out.println("🏰 Welcome to the Dungeon Game!");
        System.out.println("Your starting health is " + health + ".");
        System.out.println("----------------------------------------");

        // Loop through 5 rooms
        for (int room = 1; room <= 5; room++) {
            System.out.println("Entering room " + room + "...");
            int event = rand.nextInt(3) + 1; // Random number 1–3

            switch (event) {
                case 1:
                    // Trap event
                    System.out.println("A trap sprung! You lose 20 health!");
                    health -= 20;
                    break;

                case 2:
                    // Healing potion event
                    System.out.println("You found a healing potion! You gain 15 health!");
                    health += 15;
                    if (health > 100) {
                        System.out.println("Health capped to 100.");
                        health = 100;
                    }
                    break;

                case 3:
                    // Monster encounter
                    System.out.println("A monster appears! Guess a number (1-5) to defeat it!");
                    int monsterNumber = rand.nextInt(5) + 1; // Random 1–5
                    int guess;
                    do {
                        System.out.print("Your guess: ");
                        guess = input.nextInt();
                        if (guess != monsterNumber) {
                            System.out.println("Wrong! Try again.");
                        }
                    } while (guess != monsterNumber);
                    System.out.println("You defeated the monster!");
                    break;
            }

            // Show current health
            System.out.println("Your current health is: " + health);
            System.out.println("----------------------------------------");

            // Check if player is defeated
            if (health <= 0) {
                System.out.println("You have been defeated in room " + room + ".");
                break;
            }
        }

        // If player survives all rooms
        if (health > 0) {
            System.out.println("🎉 You cleared the dungeon! Victorious with " + health + " health!");
        }

        input.close();
    }
}
