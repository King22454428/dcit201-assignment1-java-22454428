/*
 * Name: Kingsley Edudzi Gbeve
 * Student ID: 22454428
 * Question: Q3 - Polymorphism
 */
public class HourlyEmployee extends Employee {

    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId,
                          double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        if (hourlyRate <= 0 || !Double.isFinite(hourlyRate)) {
            throw new IllegalArgumentException("Hourly rate must be greater than zero.");
        }
        if (hoursWorked < 0 || !Double.isFinite(hoursWorked)) {
            throw new IllegalArgumentException("Hours worked cannot be negative.");
        }
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        double regularHours = Math.min(hoursWorked, 160.0);
        double overtimeHours = Math.max(0.0, hoursWorked - 160.0);
        return regularHours * hourlyRate + overtimeHours * hourlyRate * 1.5;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
