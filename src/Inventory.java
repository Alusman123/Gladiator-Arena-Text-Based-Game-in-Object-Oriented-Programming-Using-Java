
import java.util.ArrayList;

public class Inventory {

    private ArrayList<Item> items = new ArrayList<>();

    // Adds an item
    public void addItem(Item item) {
        items.add(item);
        System.out.println(item.getName() + " added to inventory!");
    }

    // Shows inventory items
    public void showInventory() {

        System.out.println("\n========== INVENTORY ==========");

        if (items.isEmpty()) {
            System.out.println("Your inventory is empty.");
            return;
        }

        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i).getName());
        }
    }

    // Uses an item
    public void useItem(int index, Gladiator hero) {

        if (index < 0 || index >= items.size()) {
            System.out.println("Invalid item selection!");
            return;
        }

        Item item = items.remove(index);
        item.use(hero);
    }
}
