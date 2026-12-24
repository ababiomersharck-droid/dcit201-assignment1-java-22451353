// Name: Mershack Ababio Eyiram | Student ID: 22451353 | Question 4
import java.util.Locale;

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Your timetable is ready."));
        service.add(new EmailNotification("student@example.com", "Your registration is complete."));
        service.add(new PushNotification("tok_12345678", "A new notice is available."));
        service.add(new SmsNotification("12345", "This should fail."));
        String longMessage = "The department meeting is on Friday. Please bring your notes and arrive early. "
                + "The meeting will cover the semester timetable, project deadlines and the upcoming "
                + "laboratory sessions. Contact the department office if you have any questions.";
        service.add(new SmsNotification("0209876543", longMessage));
        double total = service.sendAll();
        System.out.printf(Locale.ROOT, "Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-15 09:00");
    }
}
