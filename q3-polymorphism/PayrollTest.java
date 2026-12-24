// Name: Mershack Ababio Eyiram | Student ID: 22451353 | Question 3
import java.util.Locale;

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Boateng", "E001", 3500),
            new HourlyEmployee("Kofi Asare", "E002", 20, 170),
            new CommissionEmployee("Efua Addo", "E003", 2000, 12000, 0.05),
            new Intern("Yaw Appiah", "E004")
        };
        for (Employee employee : staff) System.out.println(employee);
        System.out.printf(Locale.ROOT, "Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf(Locale.ROOT, "Default bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf(Locale.ROOT, "5%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 0.05));
        for (Employee employee : staff) System.out.println(Payroll.describe(employee));
        System.out.printf(Locale.ROOT, "160-hour pay: GHS %.2f%n",
                new HourlyEmployee("Boundary test", "T001", 20, 160).calculatePay());
    }
}
