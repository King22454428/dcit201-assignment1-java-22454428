/*
 * Name: Kingsley Edudzi Gbeve
 * Student ID: 22454428
 * Question: Q3 - Polymorphism
 */
public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        if (staff == null) {
            throw new IllegalArgumentException("Staff list cannot be null.");
        }
        double total = 0.0;
        for (Employee employee : staff) {
            if (employee == null) {
                throw new IllegalArgumentException("Staff list cannot contain null.");
            }
            total += employee.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee employee) {
        return calculateBonus(employee, 10.0);
    }

    public static double calculateBonus(Employee employee, double percent) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }
        if (percent < 0 || !Double.isFinite(percent)) {
            throw new IllegalArgumentException("Bonus percentage cannot be negative.");
        }
        return employee.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee employee) {
        if (employee == null) {
            return "No employee supplied.";
        }
        if (employee instanceof HourlyEmployee hourly) {
            return hourly.getName() + " worked "
                    + String.format("%.1f", hourly.getHoursWorked()) + " hours.";
        } else if (employee instanceof CommissionEmployee commission) {
            return commission.getName() + " recorded sales of GHS "
                    + String.format("%.2f", commission.getSalesTotal()) + ".";
        } else if (employee instanceof Intern) {
            return employee.getName() + " receives a fixed stipend of GHS 1200.00.";
        } else {
            return employee.getName() + " receives a fixed monthly salary.";
        }
    }
}
