// Name: Mershack Ababio Eyiram | Student ID: 22451353 | Question 4
public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) { super(recipient, message); }

    @Override
    public String getChannel() { return "Email"; }

    @Override
    public boolean isValidRecipient() {
        String address = getRecipient();
        if (address == null) return false;
        int at = address.indexOf('@');
        return at >= 0 && address.indexOf('.', at + 1) >= 0;
    }

    @Override
    public double getCost() { return 0; }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) return "Failed: invalid email recipient";
        return "Email scheduled for " + getRecipient() + " at " + dateTime;
    }
}
