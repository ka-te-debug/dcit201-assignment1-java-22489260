
/*
Name: kate Anane
Student ID: 22489260
Question: 2 - Inheritance
*/

public class Trotro extends Vehicle {

    private String route;

    public Trotro(String reg, int capacity,
                  double baseFare, String route) {
        super(reg, capacity, baseFare);
        this.route = route;
    }

    @Override
    public double calculateFare(double km) {
        return getBaseFare() + 0.80 * km;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}

