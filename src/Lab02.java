public class Lab02 {
    public static void main(String[] args) {
        // Part 4 (required): construct objects and demonstrate
        AirPurifier a = new AirPurifier("Xiaomi 4 Pro");
        AirPurifier b = new AirPurifier("Xiaomi 3H");

        // [EXTRA CREDIT] class variable/method demo
        System.out.println("1) total = " + AirPurifier.getTotalManufactured());  // [EXTRA CREDIT]

        a.turnOn();
        System.out.println("2) a.setFanSpeed(3) = " + a.setFanSpeed(3));
        System.out.println("3) b.setFanSpeed(2) = " + b.setFanSpeed(2));          // b is off, returns false
        System.out.println("4) " + a);
        System.out.println("5) " + b);

        a.updateAirQuality(30);
        b.updateAirQuality(8);
        System.out.println("6) a level = " + a.getAirQualityLevel());
        System.out.println("7) b level = " + b.getAirQualityLevel());

        a.turnOff();
        System.out.println("8) " + a);

        AirPurifier c = new AirPurifier("Xiaomi 4 Lite");

        // [EXTRA CREDIT] demonstrate class members work correctly
        System.out.println("9) total = " + AirPurifier.getTotalManufactured());  // [EXTRA CREDIT]
        System.out.println("10) classify(60) = " + AirPurifier.classifyPm25(60)); // [EXTRA CREDIT]
        System.out.println("11) max fan = " + AirPurifier.MAX_FAN_SPEED);         // [EXTRA CREDIT]
    }
}
