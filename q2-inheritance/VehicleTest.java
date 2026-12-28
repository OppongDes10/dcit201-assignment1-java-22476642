// Model solution - Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 3.0, "Madina - Circle"),
            new Taxi("GT-5678-23", 5.0, true),
            new IntercityBus("AS-2468-22", 45, 40.0, "STC"),
            new VipBus("GE-1357-25", 30, 40.0, "VIP", true)
        };
        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}