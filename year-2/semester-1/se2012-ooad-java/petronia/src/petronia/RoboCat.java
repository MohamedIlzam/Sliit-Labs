package petronia;

public class RoboCat extends RoboPet {
    public RoboCat(String name, String modelNumber, int batteryLevel) {
        super(name, modelNumber, batteryLevel);
    }

    public void climb() {
        System.out.println(getName() + " is climbing the wall!");
    }
}
