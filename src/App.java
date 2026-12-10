public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Welcome to the Gladiator Arena!");
    
        // Create two gladiators who will fight each other
Gladiator hero = new Gladiator("Maximus", 100, 15);
Gladiator enemy = new Gladiator("Brutus", 80, 12);

// Show both gladiators' starting stats
hero.showStats();
enemy.showStats();

// Keep fighting rounds until one gladiator is dead
while (hero.isAlive() && enemy.isAlive()) {
    // The hero attacks first each round
    hero.attack(enemy);
    // The enemy only fights back if it survived the hit
    if (enemy.isAlive()) {
        enemy.attack(hero);
    }
}

// Announce who won the fight
if (hero.isAlive()) {
    System.out.println(hero.getName() + " wins the fight!");
} else {
    System.out.println(enemy.getName() + " wins the fight!");
}

// Show the hero's stats after the fight
hero.showStats();

          // * Hello good day po student sorry for being a burden as a teacher i really
        // want all of you to be good if not good knowledgable in programming so i decided
        // to make this to challange you to be better, im very much sorry for this i hope one day 
        // you all understand that im doing this to prepare you for the future <3   *//
    }
}
