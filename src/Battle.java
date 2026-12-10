
import java.util.Scanner;

public class Battle {

    public static boolean start(Gladiator hero, Gladiator enemy, Scanner scanner) {
        boolean escaped = false;

        System.out.println("\n========== BATTLE START ==========");
        System.out.println(hero.getName() + " VS " + enemy.getName());

        while (hero.isAlive() && enemy.isAlive() && !escaped) {

            System.out.println("\n----------------------------------");
            System.out.println(hero.getName() + " HP: "
                    + hero.getHealth() + "/" + hero.getMaxHealth());
            System.out.println(enemy.getName() + " HP: "
                    + enemy.getHealth() + "/" + enemy.getMaxHealth());

            System.out.println("\nChoose your action:");
            System.out.println("[1] Attack");
            System.out.println("[2] Defend");
            System.out.println("[3] Run");
            System.out.print("Enter command: ");

            String command = scanner.nextLine().trim();
            boolean validAction = true;

            switch (command) {
                case "1":
                    hero.attack(enemy);
                    break;

                case "2":
                    hero.defend();
                    break;

                case "3":
                    escaped = true;
                    System.out.println(hero.getName()
                            + " escaped from the battle!");
                    break;

                default:
                    validAction = false;
                    System.out.println(
                            "Invalid command. Please choose 1, 2, or 3.");
            }

            // Enemy gets its turn after a valid player action.
            if (validAction && !escaped
                    && enemy.isAlive() && hero.isAlive()) {

                System.out.println("\n" + enemy.getName() + "'s turn!");
                enemy.attack(hero);
            }
        }

        System.out.println("\n========== BATTLE OVER ==========");

        if (escaped) {
            System.out.println(
                    "You left the arena without finishing the fight.");
        } else if (hero.isAlive()) {
            System.out.println(hero.getName() + " wins the fight!");
        } else {
            System.out.println(enemy.getName() + " wins the fight!");
        }

        return hero.isAlive() && !escaped;
    }
}
