// Name: Mershack Ababio Eyiram | Student ID: 22451353 | Question 2
import java.util.Locale;

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3, "Madina - Legon"),
            new Taxi("GT-4567-23", 10, true),
            new IntercityBus("GS-2468-24", 50, 20, "Coastal Transit"),
            new VipBus("GE-1357-24", 30, 30, "Coastal Transit", true)
        };
        for (Vehicle vehicle : vehicles) {
            System.out.printf(Locale.ROOT, "%s | 20 km fare: GHS %.2f%n",
                    vehicle.getDetails(), vehicle.calculateFare(20));
        }
        System.out.printf(Locale.ROOT, "Taxi without A/C: GHS %.2f%n",
                new Taxi("GT-1111-24", 10, false).calculateFare(20));
    }
}
