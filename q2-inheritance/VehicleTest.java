// Name: Matthew Bondzie | Student ID: 22479024 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GT-3318-24", 16, 3.00, "Kasoa - Circle"),
            new Taxi("GW-6024-23", 12.00, true),
            new IntercityBus("AS-1905-22", 48, 55.00, "Ford Transport"),
            new VipBus("GN-8801-25", 28, 75.00, "Greater Accra Express", true)
        };

        for (Vehicle vehicle : fleet) {
            System.out.println(vehicle.getDetails());
            System.out.println("  20 km fare: GHS " + String.format("%.2f", vehicle.calculateFare(20)));
        }

        System.out.println("-- extra checks --");
        Vehicle plainTaxi = new Taxi("GW-7000-21", 12.00, false);
        System.out.println(plainTaxi.getDetails());
        System.out.println("  20 km fare: GHS " + String.format("%.2f", plainTaxi.calculateFare(20)));
        System.out.println("Registration of the VIP bus: " + fleet[3].getRegistrationNumber());
        System.out.println("Company of the intercity bus: " + ((IntercityBus) fleet[2]).getCompany());
    }
}
