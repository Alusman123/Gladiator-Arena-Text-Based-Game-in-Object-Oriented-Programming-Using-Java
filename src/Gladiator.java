public class Gladiator {
    private String name;
    private int health;
    private int strength;
    private int level;

    public Gladiator(String name, int health, int strength) {
        this.name = name;
        this.health = health;
        this.strength = strength;
        this.level = 1;
    }

    public void takeDamage(int damage) {
        health = health - damage;
        if (health < 0) {
            health = 0;
        }
        System.out.println(name + " took " + damage + " damage!");
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void levelUp() {
        level++;
        health = health + 20;
        strength = strength + 5;
        System.out.println(name + " reached level " + level + "!");
    }

    public void showStats() {
        System.out.println("Name: " + name);
        System.out.println("Level: " + level);
        System.out.println("Health: " + health);
        System.out.println("Strength: " + strength);
    }
}