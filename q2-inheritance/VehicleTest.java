// Name: Bernard Amprofi | Student ID: 22462553 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GT-2211-23", 15, 3.00, "Madina - Circle"),
            new Taxi("GW-4455-22", 10.00, true),
            new Taxi("GE-7788-21", 10.00, false),
            new IntercityBus("AS-9090-24", 45, 20.00, "STC"),
            new VipBus("GN-1001-25", 30, 20.00, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getClass().getSimpleName() + ": " + v.getDetails());
            System.out.printf("  Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}
