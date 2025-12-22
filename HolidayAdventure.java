import java.util.Scanner;
import java.util.Random;

public class HolidayAdventure {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        boolean playAgain = true;

        while (playAgain) {
            System.out.print("Enter your hero's name: ");
            String heroName = input.nextLine();

            int health = 100;
            System.out.println("\nHappy Holidays, " + heroName + "!");
            System.out.println("A winter storm threatens the village.");
            System.out.println("You begin your journey with " + health + " health.\n");

            System.out.println("A snowstorm blocks your path.");
            System.out.println("1. Push through the blizzard");
            System.out.println("2. Take shelter in a cabin");
            System.out.print("Choose 1 or 2: ");
            int choice1 = input.nextInt();

            if (choice1 == 1) {
                int damage = rand.nextInt(25) + 20;
                health -= damage;
                System.out.println(heroName + " is frozen by the storm and loses " + damage + " health.");
            } else {
                health += 10;
                System.out.println(heroName + " warms up by the fire and gains 10 health.");
            }

            System.out.println("Health: " + health + "\n");

            if (health <= 0) {
                System.out.println(heroName + " froze in the blizzard. Game over.");
                playAgain = restart(input);
                continue;
            }

            System.out.println("You hear bells in the distance.");
            System.out.println("1. Follow the bells");
            System.out.println("2. Ignore them and cut through the forest");
            System.out.print("Choose 1 or 2: ");
            int choice2 = input.nextInt();

            if (choice2 == 1) {
                int heal = rand.nextInt(20) + 10;
                health += heal;
                System.out.println("Santa’s elves help " + heroName + " and restore " + heal + " health.");
            } else {
                int damage = rand.nextInt(30) + 15;
                health -= damage;
                System.out.println(heroName + " is attacked by icy spirits and loses " + damage + " health.");
            }

            System.out.println("Health: " + health + "\n");

            if (health <= 0) {
                System.out.println(heroName + " was lost to the winter forest.");
                playAgain = restart(input);
                continue;
            }

            System.out.println("A massive Frost Giant guards the village!");
            System.out.println("1. Fight the Frost Giant");
            System.out.println("2. Attempt to distract it with gifts");
            System.out.print("Choose 1 or 2: ");
            int choice3 = input.nextInt();

            if (choice3 == 1) {
                int damage = rand.nextInt(50) + 30;
                health -= damage;
                System.out.println(heroName + " battles the Frost Giant and loses " + damage + " health.");
            } else {
                if (rand.nextBoolean()) {
                    System.out.println("The Frost Giant is distracted by the gifts!");
                    System.out.println(heroName + " saves the village and spreads holiday cheer!");
                } else {
                    health -= 40;
                    System.out.println("The gifts fail. The Frost Giant attacks!");
                }
            }

            System.out.println("Final health: " + health + "\n");

            if (health > 0) {
                System.out.println("Victory! " + heroName + " saved the village just in time for the holidays!");
            } else {
                System.out.println(heroName + " was defeated. The winter grows darker...");
            }

            playAgain = restart(input);
        }

        System.out.println("Thanks for playing! Happy Holidays!");
        input.close();
    }

    public static boolean restart(Scanner input) {
        System.out.print("\nWould you like to play again? (yes/no): ");
        input.nextLine();
        String answer = input.nextLine().toLowerCase();
        return answer.equals("yes");
    }
}
