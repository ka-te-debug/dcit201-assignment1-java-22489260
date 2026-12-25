/*
Name: Kate Anane
Student ID: 22489260
Question: 3 - polymorphism
*/
public abstract class Employee {

    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public abstract double calculatePay();

    public abstract String getRole();
}