package petronia;

public class PetroniaTest {
    public static void main(String[] args) {
        RoboDog dog = new RoboDog("Bolt", "D-101", 80);
        RoboCat cat = new RoboCat("Whiskers", "C-202", 60);
        RoboBird bird = new RoboBird("Sky", "B-303", 50);

        System.out.println("=== RoboPets in Petronia ===");
        dog.displayInfo();
        cat.displayInfo();
        bird.displayInfo();

        System.out.println("\n=== Demonstrating Abilities ===");
        dog.guard();
        cat.climb();
        bird.fly();

        System.out.println("\n=== Recharging RoboPets ===");
        dog.recharge();
        cat.recharge();
        bird.recharge();
    }
}
