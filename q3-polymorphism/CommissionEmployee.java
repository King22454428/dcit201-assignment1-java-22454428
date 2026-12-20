/*
 * Name: Kingsley Edudzi Gbeve
 * Student ID: 22454428
 * Question: Q3 - Polymorphism
 */
public class CommissionEmployee extends Employee {

    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        if (salesTotal < 0 || !Double.isFinite(salesTotal)) {
            throw new IllegalArgumentException("Sales total cannot be negative.");
        }
        if (commissionRate < 0 || commissionRate > 1 || !Double.isFinite(commissionRate)) {
            throw new IllegalArgumentException("Commission rate must be between 0 and 1.");
        }
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
