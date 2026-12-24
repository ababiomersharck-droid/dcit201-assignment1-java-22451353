// Name: Mershack Ababio Eyiram | Student ID: 22451353 | Question 4
import java.util.Locale;
import java.util.Objects;

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = Objects.requireNonNull(message, "Message cannot be null");
    }

    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }
    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) return "Failed: invalid recipient for " + getChannel();
        String preview = message.length() > 30 ? message.substring(0, 30) + "..." : message;
        return String.format(Locale.ROOT, "%s to %s | %s | GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}
