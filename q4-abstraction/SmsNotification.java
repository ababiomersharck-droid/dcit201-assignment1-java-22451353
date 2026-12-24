// Name: Mershack Ababio Eyiram | Student ID: 22451353 | Question 4
import java.util.Locale;

public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) { super(recipient, message); }

    @Override
    public String getChannel() { return "SMS"; }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0[0-9]{9}");
    }

    @Override
    public double getCost() { return Math.ceil(getMessage().length() / 160.0) * 0.05; }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) return "Failed: invalid SMS recipient";
        return String.format(Locale.ROOT, "SMS scheduled for %s at %s", getRecipient(), dateTime);
    }
}
