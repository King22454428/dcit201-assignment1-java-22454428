/*
 * Name: Kingsley Edudzi Gbeve
 * Student ID: 22454428
 * Question: Q3 - Polymorphism
 */
import java.util.Locale;

public class Employee {

    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        if (name == null || name.isBlank() || staffId == null || staffId.isBlank()) {
            throw new IllegalArgumentException("Employee name and ID are required.");
        }
        if (monthlySalary < 0 || !Double.isFinite(monthlySalary)) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }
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

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        return String.format(Locale.US,
                "Staff ID: %s | Name: %s | Role: %s | Pay: GHS %.2f",
                getStaffId(), getName(), getRole(), calculatePay());
    }
}
