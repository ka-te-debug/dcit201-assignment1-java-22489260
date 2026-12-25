/*
Name: Kate Anane
Student ID: 22489260
Question: 3 - polymorphism
*/
public class Payroll {

    // Calculate default bonus of 5%
    public double calculateBonus(Employee employee) {
        return employee.calculatePay() * 0.05;
    }

    // Calculate bonus using a custom percentage
    public double calculateBonus(Employee employee, double percentage) {
        return employee.calculatePay() * (percentage / 100);
    }

    // Calculate total payroll
    public double totalPayroll(Employee[] employees) {
        double total = 0;

        for (Employee employee : employees) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Display employee information
    public void describe(Employee employee) {

        System.out.println("Name: " + employee.getName());
        System.out.println("Staff ID: " + employee.getStaffId());
        System.out.println("Role: " + employee.getRole());
        System.out.println("Pay: GH₵" + employee.calculatePay());

        if (employee instanceof HourlyEmployee) {
            System.out.println("Employment Type: Hourly");
        } else if (employee.getClass().getSimpleName().equals("CommissionEmployee")
                || "Commission".equalsIgnoreCase(employee.getRole())) {
            System.out.println("Employment Type: Commission");
        } else if ("Intern".equalsIgnoreCase(employee.getRole())
                || "Internship".equalsIgnoreCase(employee.getRole())) {
            System.out.println("Employment Type: Internship");
        }

        System.out.println("--------------------------------");
    }
}