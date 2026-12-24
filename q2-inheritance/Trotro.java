// Name: Mershack Ababio Eyiram | Student ID: 22451353 | Question 2
public class Trotro extends Vehicle {
    private final String route;

    public Trotro(String reg, int capacity, double baseFare, String route) {
        super(reg, capacity, baseFare);
        this.route = route;
    }

    @Override
    public double calculateFare(double km) { return baseFare + 0.80 * km; }

    @Override
    public String getDetails() { return super.getDetails() + " | Route: " + route; }
}
