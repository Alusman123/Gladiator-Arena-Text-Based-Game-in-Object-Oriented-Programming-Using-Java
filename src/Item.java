
public class Item {

    private String name;
    private int price;
    private int healing;

    public Item(String name, int price, int healing) {
        this.name = name;
        this.price = price;
        this.healing = healing;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getHealing() {
        return healing;
    }

    public void use(Gladiator hero) {
        hero.heal(healing);
        System.out.println(name + " used!");
    }
}
