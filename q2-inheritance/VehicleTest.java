/*
 * Name: Kingsley Edudzi Gbeve
 * Student ID: 22454428
 * Question: Q2 - Inheritance
 */
public class VehicleTest {

    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Adenta"),
            new Taxi("GR-5678-25", 10.00, true),
            new IntercityBus("AS-4321-25", 50, 25.00, "STC"),
            new VipBus("VIP-1001-26", 32, 40.00, "OA Travel", true)
        };

        System.out.println("Q2: TRANSPORT FARES TEST (20 km)");
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("20 km fare: GHS %.2f%n", vehicle.calculateFare(20));
            System.out.println();
        }
    }
}
