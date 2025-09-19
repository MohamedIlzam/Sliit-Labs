package petronia;

public class RoboPet {
    private String name;
    private String modelNumber;
    private int batteryLevel;

    public RoboPet(String name, String modelNumber, int batteryLevel) {
        this.name = name;
        this.modelNumber = modelNumber;
        this.batteryLevel = batteryLevel;
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getModelNumber() { return modelNumber; }
    public void setModelNumber(String modelNumber) { this.modelNumber = modelNumber; }

    public int getBatteryLevel() { return batteryLevel; }
    public void setBatteryLevel(int batteryLevel) { this.batteryLevel = batteryLevel; }

    public void recharge() {
        batteryLevel = 100;
        System.out.println(name + " is now fully recharged! Battery level = " + batteryLevel + "%");
    }

    public void displayInfo() {
        System.out.println("Name: " + name +
                ", Model: " + modelNumber +
                ", Battery: " + batteryLevel + "%");
    }
}
