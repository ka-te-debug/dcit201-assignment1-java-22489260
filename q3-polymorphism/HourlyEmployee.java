/*
Name: Kate Anane
Student ID: 22489260
Question: 3 - polymorphism
*/
public class HourlyEmployee extends Employee {

    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId,
                          double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hourlyRate * hoursWorked;
        } else {
            return (160 * hourlyRate)
                    + ((hoursWorked - 160) * hourlyRate * 1.5);
        }
    }

    @Override
    public String getRole() {
        return "Hourly Employee";
    }
}

