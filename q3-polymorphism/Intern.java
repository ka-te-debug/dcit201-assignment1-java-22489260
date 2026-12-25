/*
Name: Kate Anane
Student ID: 22489260
Question: 3 - polymorphism
*/
public class Intern extends Employee {

    public Intern(String name, String staffId) {
        super(name, staffId, 1200);
    }

    @Override
    public double calculatePay() {
        return 1200;
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}