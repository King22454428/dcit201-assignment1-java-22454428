/*
 * Name: Kingsley Edudzi Gbeve
 * Student ID: 22454428
 * Question: Q3 - Polymorphism
 */
public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "STF001", 3500.00),
            new HourlyEmployee("Kojo Asare", "STF002", 25.00, 170.0),
            new CommissionEmployee("Esi Boateng", "STF003", 2500.00, 12000.00, 0.05),
            new Intern("Yaw Owusu", "STF004")
        };

        System.out.println("Q3: STAFF PAYROLL TEST");
        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus (10%%) for Esi: GHS %.2f%n",
                Payroll.calculateBonus(staff[2]));
        System.out.printf("Custom bonus (15%%) for Esi: GHS %.2f%n",
                Payroll.calculateBonus(staff[2], 15.0));

        System.out.println("\nEmployee descriptions:");
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
