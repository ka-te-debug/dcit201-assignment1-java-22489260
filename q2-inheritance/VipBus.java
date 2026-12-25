
/*
Name: kate Anane
Student ID: 22489260
Question: 2 - Inheritance
*/

public class VipBus extends IntercityBus {

    private boolean hasWifi;

    public VipBus(String reg, int capacity,
                  double baseFare, String company,
                  boolean hasWifi) {
        super(reg, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    public double calculateFare(double km) {
        return super.calculateFare(km) * 1.5;
    }

    public String getDetails() {
        return super.toString()
                + " | Wi-Fi: " + hasWifi;
    }
}
