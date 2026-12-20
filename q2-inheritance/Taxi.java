/*
 * Name: Kingsley Edudzi Gbeve
 * Student ID: 22454428
 * Question: Q2 - Inheritance
 */
public class Taxi extends Vehicle {

    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double normalFare = super.calculateFare(km);
        return airConditioned ? normalFare * 1.20 : normalFare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: "
                + (airConditioned ? "Yes" : "No");
    }
}
