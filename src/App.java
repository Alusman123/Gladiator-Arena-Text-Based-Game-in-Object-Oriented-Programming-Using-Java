public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Welcome to the Gladiator Arena!");
    
        Gladiator hero = new Gladiator("Maximus", 100, 15);
hero.showStats();
hero.takeDamage(30);
hero.showStats();
hero.levelUp();
hero.showStats();
System.out.println("Is Maximus alive? " + hero.isAlive());

          // * Hello good day po student sorry for being a burden as a teacher i really
        // want all of you to be good if not good knowledgable in programming so i decided
        // to make this to challange you to be better, im very much sorry for this i hope one day 
        // you all understand that im doing this to prepare you for the future <3   *//
    }
}
