package petronia;

public class RoboBird extends RoboPet {
    public RoboBird(String name, String modelNumber, int batteryLevel) {
        super(name, modelNumber, batteryLevel);
    }

    public void fly() {
        System.out.println(getName() + " is flying in the sky!");
    }
}
