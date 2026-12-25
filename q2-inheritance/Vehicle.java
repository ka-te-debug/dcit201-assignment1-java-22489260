
/*
Name: kate Anane
Student ID: 22489260
Question: 2 - Inheritance
*/

public class Vehicle {

    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;

    public static final double RATE_PER_KM = 1.50;

    // Constructor
    public Vehicle(String registrationNumber, int capacity,
                   double baseFare) {

        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    // Get registration number
    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    // Get capacity
    public int getCapacity() {
        return capacity;
    }

    // Calculate normal vehicle fare
    public double calculateFare(double km) {
        return baseFare + RATE_PER_KM * km;
    }

    public double getBaseFare() {
        return baseFare;
    }
    
    // Return vehicle details
    public String getDetails() {
        return "Reg: " + registrationNumber
                + " | Capacity: " + capacity;
    }
}


    

