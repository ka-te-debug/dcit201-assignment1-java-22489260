/*
Name: Kate Anane
Student ID: 22489260
Question: 3 - polymorphism
*/
public class PayrollTest {

    public static void main(String[] args) {

        Employee emp1 = new HourlyEmployee(
                "Ama", "EMP001", 20, 180);

        Employee emp2 = new CommissionEmployee(
                "Kwame", "EMP002", 3000, 10000, 0.10);

        Employee emp3 = new Intern(
                "Akosua", "EMP003");

        Employee[] employees = {emp1, emp2, emp3};

        Payroll payroll = new Payroll();

        System.out.println("EMPLOYEE PAYROLL REPORT");
        System.out.println("================================");

        for (Employee employee : employees) {
            payroll.describe(employee);

            System.out.println("Default Bonus: GH₵"
                    + payroll.calculateBonus(employee));

            System.out.println("Custom Bonus (10%): GH₵"
                    + payroll.calculateBonus(employee, 10));

            System.out.println();
        }

        System.out.println("================================");
        System.out.println("TOTAL PAYROLL: GH₵"
                + payroll.totalPayroll(employees));
    }
}