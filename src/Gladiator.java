public class Gladiator {
    private String name;
    private int health;
    private int strength;

    public Gladiator(String name, int health, int strength) {
        this.name = name;
        this.health = health;
        this.strength = strength;
    }

    public void showStats() {
        System.out.println("Name: " + name);
        System.out.println("Health: " + health);
        System.out.println("Strength: " + strength);
    }
}
