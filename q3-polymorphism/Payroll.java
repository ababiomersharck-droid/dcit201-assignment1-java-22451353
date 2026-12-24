// Name: Mershack Ababio Eyiram | Student ID: 22451353 | Question 3
import java.util.Locale;

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee employee : staff) total += employee.calculatePay();
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 0.10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee hourly) {
            return String.format(Locale.ROOT, "%s worked %.1f hours.", e.getName(), hourly.getHoursWorked());
        }
        if (e instanceof CommissionEmployee commission) {
            return String.format(Locale.ROOT, "%s sold GHS %.2f.", e.getName(), commission.getSalesTotal());
        }
        return e.getName() + " is on a fixed amount.";
    }
}
