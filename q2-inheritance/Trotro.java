// Name: Matthew Bondzie | Student ID: 22479024 | Question 2
public class Trotro extends Vehicle {
    private final String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    @Override
    public double calculateFare(double km) {
        return baseFare + (0.80 * km);
    }

    @Override
    public String getDetails() {
        String basic = super.getDetails();
        return basic + " | Route: " + route;
    }
}
