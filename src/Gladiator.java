// This class is the blueprint for every gladiator in the game
    public class Gladiator {
// The gladiator's name        
    private String name;
// How much health the gladiator has left
    private int health;
// How strong the gladiator is
    private int strength;
// The gladiator's current level (starts at 1)
    private int level;
    
// Runs when a new gladiator is created and sets its starting stats
    public Gladiator(String name, int health, int strength) {
        this.name = name;
        this.health = health;
        this.strength = strength;
        this.level = 1;
    }

        // Gives back the gladiator's name so other classes can read it
    public String getName() {
        return name;
    }

    // Gives back the gladiator's current health so other classes can read it
    public int getHealth() {
        return health;
    }

    // Attacks another gladiator and deals damage equal to this gladiator's strength
    public void attack(Gladiator target) {
        // Show who is attacking whom
        System.out.println(name + " attacks " + target.getName() + "!");
        // Make the target take damage equal to this gladiator's strength
        target.takeDamage(strength);
    }

// Lowers health by the damage amount and never lets it go below 0
    public void takeDamage(int damage) {
        health = health - damage;
        if (health < 0) {
            health = 0;
        }
        System.out.println(name + " took " + damage + " damage!");
    }

  // Gives back true while health is above 0      
    public boolean isAlive() {
        return health > 0;
    }

  // Raises the level by 1 and adds 20 health and 5 strength
    public void levelUp() {
        level++;
        health = health + 20;
        strength = strength + 5;
        System.out.println(name + " reached level " + level + "!");
    }
  
// Prints the gladiator's name, level, health and strength
    public void showStats() {
        System.out.println("Name: " + name);
        System.out.println("Level: " + level);
        System.out.println("Health: " + health);
        System.out.println("Strength: " + strength);
    }
}
