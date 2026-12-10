
public class App {

    public static void main(String[] args) {

        System.out.println("Welcome to the Gladiator Arena!");

        // Create the player and enemy.
        Gladiator hero = new Gladiator("Maximus", 100, 15);
        Gladiator enemy = new Gladiator("Brutus", 80, 12);

        // Display starting information.
        System.out.println("\n========== YOUR GLADIATOR ==========");
        hero.showStats();

        System.out.println("\n========== YOUR OPPONENT ==========");
        enemy.showStats();

        // Start the interactive battle.
        Battle.start(hero, enemy);

        // Display final player stats.
        System.out.println("\n========== FINAL PLAYER STATS ==========");
        hero.showStats();
    }
}
