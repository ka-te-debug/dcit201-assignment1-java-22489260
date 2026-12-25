
/*
Name: kate Anane
Student ID: 22489260
Question: 2 - Inheritance
*/

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00,
                    "Madina - Legon"),

            new Taxi("GR-5678-24", 20.00, true),

            new IntercityBus("GR-9012-24", 50, 30.00,
                    "STC"),

            new VipBus("GR-3456-24", 40, 50.00,
                    "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));

            System.out.println("--------------------------------");
        }
    }
}
