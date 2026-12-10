
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        System.out.println("Welcome to the Gladiator Arena!");

        Gladiator hero = new Gladiator("Maximus", 100, 15);

        // Create shop and inventory
        Inventory inventory = new Inventory();
        Shop shop = new Shop();

        int round = 1;
        boolean continueArena = true;

        try (Scanner scanner = new Scanner(System.in)) {

            while (continueArena) {

                String enemyName;

                if (round == 1) {
                    enemyName = "Brutus";
                } else if (round == 2) {
                    enemyName = "Spartacus";
                } else if (round == 3) {
                    enemyName = "The Champion";
                } else {
                    enemyName = "Arena Gladiator " + round;
                }

                int enemyHealth = 80 + ((round - 1) * 20);
                int enemyStrength = 12 + ((round - 1) * 2);

                Gladiator enemy = new Gladiator(
                        enemyName, enemyHealth, enemyStrength);

                System.out.println("\n========== ARENA ROUND "
                        + round + " ==========");

                System.out.println("\n========== YOUR GLADIATOR ==========");
                hero.showStats();

                System.out.println("\n========== YOUR OPPONENT ==========");
                enemy.showStats();

                boolean won = Battle.start(hero, enemy, scanner);

                if (won) {

                    System.out.println("\nYou won Round " + round + "!");

                    hero.levelUp();
                    round++;

                    // Menu between rounds
                    boolean inMenu = true;

                    while (inMenu) {

                        System.out.println("\n========== ARENA MENU ==========");
                        System.out.println("[1] Visit Shop");
                        System.out.println("[2] View Inventory");
                        System.out.println("[3] Use Health Potion");
                        System.out.println("[4] Continue Arena");
                        System.out.print("Choose: ");

                        String choice = scanner.nextLine();

                        switch (choice) {

                            case "1":
                                shop.showShop();
                                System.out.print("Choose an item: ");

                                int shopChoice = Integer.parseInt(
                                        scanner.nextLine());

                                shop.buyItem(shopChoice, inventory);
                                break;

                            case "2":
                                inventory.showInventory();
                                break;

                            case "3":
                                inventory.showInventory();

                                System.out.print("Enter item number: ");

                                int itemChoice = Integer.parseInt(
                                        scanner.nextLine());

                                inventory.useItem(itemChoice - 1, hero);
                                break;

                            case "4":
                                inMenu = false;
                                System.out.println(
                                        "Preparing for the next battle!");
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }
                    }

                } else {
                    continueArena = false;
                }
            }
        }

        System.out.println("\n========== ARENA FINISHED ==========");
        System.out.println("\n========== FINAL PLAYER STATS ==========");
        hero.showStats();
    }
}


