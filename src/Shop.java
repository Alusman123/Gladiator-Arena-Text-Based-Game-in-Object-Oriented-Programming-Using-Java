
public class Shop {

    private int coins = 100;

    // Shows the shop
    public void showShop() {
        System.out.println("\n========== SHOP ==========");
        System.out.println("Coins: " + coins);
        System.out.println("[1] Health Potion - 50 coins");
        System.out.println("[2] Exit Shop");
    }

    // Buys an item
    public void buyItem(int choice, Inventory inventory) {

        if (choice == 1) {

            if (coins >= 50) {
                Item potion = new Item("Health Potion", 50, 30);

                inventory.addItem(potion);
                coins -= 50;

                System.out.println("Health Potion purchased!");
            } else {
                System.out.println("Not enough coins!");
            }

        } else {
            System.out.println("Leaving the shop.");
        }
    }

    // Adds coins after winning a battle
    public void addCoins(int amount) {
        coins += amount;

        System.out.println("Reward earned: " + amount + " coins!");
        System.out.println("Total coins: " + coins);
    }
}

