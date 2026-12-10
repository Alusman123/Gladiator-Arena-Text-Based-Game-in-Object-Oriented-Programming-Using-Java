
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            boolean running = true;

            while (running) {

                System.out.println("\n================================");
                System.out.println("        GLADIATOR ARENA");
                System.out.println("================================");
                System.out.println("[1] Start Game");
                System.out.println("[2] Introduction");
                System.out.println("[3] How to Play");
                System.out.println("[4] Exit Game");
                System.out.print("Choose an option: ");

                String choice = scanner.nextLine();

                switch (choice) {

                    case "1":
                        startGame(scanner);
                        running = false;
                        break;

                    case "2":
                        showIntroduction(scanner);
                        break;

                    case "3":
                        showInstructions(scanner);
                        break;

                    case "4":
                        System.out.println("Thanks for playing!");
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        }
    }

    // Shows Maximus's introduction
    public static void showIntroduction(Scanner scanner) {

        System.out.println("\n========== INTRODUCTION ==========");
        System.out.println("In the Roman Empire, a gladiator");
        System.out.println("named Maximus enters the arena.");
        System.out.println();
        System.out.println("He must face powerful opponents");
        System.out.println("and prove his strength through");
        System.out.println("every battle.");
        System.out.println();
        System.out.println("His journey to become the champion");
        System.out.println("of the arena begins now!");
        System.out.println("==================================");

        System.out.println("\nPress Enter to return to Main Menu...");
        scanner.nextLine();
    }

    // Shows the game instructions
    public static void showInstructions(Scanner scanner) {

        System.out.println("\n========== HOW TO PLAY ==========");
        System.out.println("[1] Attack - Attack your opponent");
        System.out.println("[2] Defend - Reduce incoming damage");
        System.out.println("[3] Run - Escape from battle");
        System.out.println();
        System.out.println("Win battles to level up.");
        System.out.println("Visit the shop to buy health potions.");
        System.out.println("Use potions to restore your health.");
        System.out.println("=================================");

        System.out.println("\nPress Enter to return to Main Menu...");
        scanner.nextLine();
    }

    // Starts the arena game
    public static void startGame(Scanner scanner) {

        System.out.println("\nWelcome to the Gladiator Arena!");

        Gladiator hero = new Gladiator("Maximus", 100, 15);

        // Create shop and inventory
        Inventory inventory = new Inventory();
        Shop shop = new Shop();

        // Starting game introduction
        System.out.println("\n================================");
        System.out.println("       THE ARENA AWAITS");
        System.out.println("================================");
        System.out.println("Gladiator: " + hero.getName());
        System.out.println("Starting Level: 1");
        System.out.println("Starting Health: " + hero.getHealth());
        System.out.println();
        System.out.println("Your first opponent is Brutus.");
        System.out.println("Prepare yourself, Maximus!");
        System.out.println("================================");

        System.out.println("\nPress Enter to begin...");
        scanner.nextLine();

        int round = 1;
        boolean continueArena = true;

        // Arena statistics
        int battlesWon = 0;
        int battlesLost = 0;
        int roundsCompleted = 0;

        while (continueArena) {

            String enemyName;
            String enemyDescription;

            if (round == 1) {
                enemyName = "Brutus";
                enemyDescription = "A powerful fighter who relies on strong attacks.";
            } else if (round == 2) {
                enemyName = "Spartacus";
                enemyDescription = "An experienced gladiator known for his strength.";
            } else if (round == 3) {
                enemyName = "The Champion";
                enemyDescription = "The strongest fighter in the arena.";
            } else {
                enemyName = "Arena Gladiator " + round;
                enemyDescription = "A skilled fighter who becomes stronger each round.";
            }

            int enemyHealth = 80 + ((round - 1) * 20);
            int enemyStrength = 12 + ((round - 1) * 2);

            Gladiator enemy = new Gladiator(
                    enemyName, enemyHealth, enemyStrength);

            System.out.println("\n========== ARENA ROUND "
                    + round + " ==========");

            // Show enemy description
            System.out.println("\n========== ENEMY DESCRIPTION ==========");
            System.out.println("Opponent: " + enemyName);
            System.out.println(enemyDescription);
            System.out.println("========================================");

            System.out.println("\n========== YOUR GLADIATOR ==========");
            hero.showStats();

            System.out.println("\n========== YOUR OPPONENT ==========");
            enemy.showStats();

            boolean won = Battle.start(hero, enemy, scanner);

            if (won) {

                battlesWon++;
                roundsCompleted++;

                System.out.println("\nYou won Round " + round + "!");

                // Give coins as a reward
                shop.addCoins(50);

                hero.levelUp();

                // Check if Maximus defeated The Champion
                if (round == 3) {

                    System.out.println("\n================================");
                    System.out.println("          THE END");
                    System.out.println("================================");
                    System.out.println("Maximus has defeated The Champion!");
                    System.out.println();
                    System.out.println("MAXIMUS HAS CLAIMED HIS FREEDOM!");
                    System.out.println("His days in the arena are over.");
                    System.out.println("His legend will live forever!");
                    System.out.println("================================");

                    continueArena = false;

                } else {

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

                        String menuChoice = scanner.nextLine();

                        switch (menuChoice) {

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
                }

            } else {

                if (!hero.isAlive()) {
                    battlesLost++;
                }

                continueArena = false;
            }
        }

        // Display arena statistics
        System.out.println("\n========== ARENA FINISHED ==========");

        System.out.println("\n========== ARENA STATISTICS ==========");
        System.out.println("Battles Won: " + battlesWon);
        System.out.println("Battles Lost: " + battlesLost);
        System.out.println("Rounds Completed: " + roundsCompleted);

        System.out.println("\n========== FINAL PLAYER STATS ==========");
        hero.showStats();
    }
}






