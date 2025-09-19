package petronia;

public class RoboDog extends RoboPet {
    public RoboDog(String name, String modelNumber, int batteryLevel) {
        super(name, modelNumber, batteryLevel);
    }

    public void guard() {
        System.out.println(getName() + " is guarding the house!");
    }
}
