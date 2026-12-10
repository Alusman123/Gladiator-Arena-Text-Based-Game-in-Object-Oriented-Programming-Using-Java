

// This class is the blueprint for every gladiator in the game
public class Gladiator {

    // The gladiator's name
    private String name;

    // Current and maximum health
    private int health;
    private int maxHealth;

    // How strong the gladiator is
    private int strength;

    // The gladiator's current level
    private int level;

    // Checks whether the gladiator is defending
    private boolean defending;

    // Runs when a new gladiator is created
    public Gladiator(String name, int health, int strength) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.strength = strength;
        this.level = 1;
        this.defending = false;
    }

    // Returns the gladiator's name
    public String getName() {
        return name;
    }

    // Returns current health
    public int getHealth() {
        return health;
    }

    // Returns maximum health
    public int getMaxHealth() {
        return maxHealth;
    }

    // Attacks another gladiator
    public void attack(Gladiator target) {
        System.out.println(name + " attacks " + target.getName() + "!");
        target.takeDamage(strength);
    }

    // Activates defense
    public void defend() {
        defending = true;
        System.out.println(name + " is defending!");
    }

    // Reduces health when taking damage
    public void takeDamage(int damage) {

        // Defense reduces incoming damage by half
        if (defending) {
            damage = (damage + 1) / 2;
            defending = false;
            System.out.println(name + " blocked some damage!");
        }

        health = health - damage;

        if (health < 0) {
            health = 0;
        }

        System.out.println(name + " took " + damage + " damage!");
    }

    // Checks if the gladiator is alive
    public boolean isAlive() {
        return health > 0;
    }

    // Increases level, health, maximum health, and strength
    public void levelUp() {
        level++;
        health += 20;
        maxHealth += 20;
        strength += 5;

        System.out.println(name + " reached level " + level + "!");
    }

    // Displays gladiator information
    public void showStats() {
        System.out.println("Name: " + name);
        System.out.println("Level: " + level);
        System.out.println("Health: " + health);
        System.out.println("Strength: " + strength);
    }

    // Restores the gladiator's health
    public void heal(int amount) {
        health += amount;

        if (health > maxHealth) {
            health = maxHealth;
        }

        System.out.println(name + " recovered " + amount + " HP!");
    }
}


