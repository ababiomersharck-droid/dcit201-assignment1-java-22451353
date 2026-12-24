// Name: Mershack Ababio Eyiram | Student ID: 22451353 | Question 1
import java.time.LocalDate;
import java.util.Locale;

public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    private LocalDate withdrawalDate = LocalDate.now();
    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException("Phone must be 10 digits starting with 0.");
        }
        if (!validPin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
    }

    private static boolean validPin(String value) {
        return value != null && value.matches("[0-9]{4}");
    }

    private boolean canDeposit(double amount) {
        return Double.isFinite(amount) && amount > 0 && Double.isFinite(balance + amount);
    }

    public boolean deposit(double amount) {
        if (!canDeposit(amount)) return false;
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        LocalDate today = LocalDate.now();
        double used = today.equals(withdrawalDate) ? withdrawnToday : 0.0;
        if (!this.pin.equals(pin) || !Double.isFinite(amount) || amount <= 0
                || amount > balance || used + amount > DAILY_LIMIT) return false;
        withdrawalDate = today;
        withdrawnToday = used + amount;
        balance -= amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this || !to.canDeposit(amount)) return false;
        if (!withdraw(amount, pin)) return false;
        return to.deposit(amount);
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin) || !validPin(newPin)) return false;
        pin = newPin;
        return true;
    }

    public String getOwnerName() { return ownerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getBalance() { return balance; }
    public int getTransactionCount() { return transactionCount; }
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}

