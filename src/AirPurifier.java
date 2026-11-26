public class AirPurifier {

    // region Extra credit: class variables
    public static final int MAX_FAN_SPEED = 3;
    private static int totalManufactured = 0;
    // endregion

    // instance variables
    private final String model;
    private boolean isOn;
    private int fanSpeed;
    private int pm25;

    public AirPurifier(String model) {
        this.model = model;
        this.isOn = false;
        this.fanSpeed = 0;
        this.pm25 = 0;
        totalManufactured++; // extra credit
    }

    // instance methods
    public void turnOn() {
        isOn = true;
        if (fanSpeed == 0) {
            fanSpeed = 1;
        }
    }

    public void turnOff() {
        isOn = false;
        fanSpeed = 0;
    }

    public boolean setFanSpeed(int speed) {
        if (!isOn || speed < 1 || speed > MAX_FAN_SPEED) {
            return false;
        }
        fanSpeed = speed;
        return true;
    }

    public void updateAirQuality(int pm25) {
        this.pm25 = pm25;
    }

    public String getAirQualityLevel() {
        return classifyPm25(pm25);
    }

    public String getModel() {
        return model;
    }

    public boolean isOn() {
        return isOn;
    }

    public int getFanSpeed() {
        return fanSpeed;
    }

    @Override
    public String toString() {
        return "AirPurifier[model=" + model + ", on=" + isOn
                + ", fan=" + fanSpeed + ", pm25=" + pm25 + "]";
    }

    // region Extra credit: class methods
    public static int getTotalManufactured() {
        return totalManufactured;
    }

    public static String classifyPm25(int pm25) {
        if (pm25 <= 25) return "Good";
        if (pm25 <= 50) return "Moderate";
        return "Poor";
    }
}
