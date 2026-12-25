/*
Name: Kate Anane
Student ID: 22489260
Question: 3 - polymorphism
*/
public class CommissionEmployee extends Employee {

    private double sales;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId,
                              double baseSalary, double sales,
                              double commissionRate) {
        super(name, staffId, baseSalary);
        this.sales = sales;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculatePay() {
        return getMonthlySalary() + (sales * commissionRate);
    }

    @Override
    public String getRole() {
        return "Commission Employee";
    }
}