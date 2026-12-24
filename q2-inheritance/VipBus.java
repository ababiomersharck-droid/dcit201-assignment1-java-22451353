// Name: Mershack Ababio Eyiram | Student ID: 22451353 | Question 2
public class VipBus extends IntercityBus {
    private final boolean hasWifi;

    public VipBus(String reg, int capacity, double baseFare, String company, boolean hasWifi) {
        super(reg, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) { return 1.5 * super.calculateFare(km); }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "Yes" : "No");
    }
}
