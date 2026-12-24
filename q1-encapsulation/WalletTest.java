// Name: Mershack Ababio Eyiram | Student ID: 22451353 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Owusu", "0209876543", "5678");
        System.out.println("Valid deposit: " + ama.deposit(7000));
        System.out.println("Invalid deposit: " + ama.deposit(0));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(100, "0000"));
        System.out.println("Valid withdrawal: " + ama.withdraw(1000, "1234"));
        System.out.println("Transfer: " + ama.transfer(kojo, 500, "1234"));
        System.out.println("Over balance: " + ama.withdraw(9000, "1234"));
        System.out.println("Over daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("Wrong old PIN: " + ama.changePin("0000", "4321"));
        System.out.println("Invalid new PIN: " + ama.changePin("1234", "12"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));
        System.out.println("Old PIN after change: " + ama.withdraw(1, "1234"));
        System.out.println("Null transfer: " + ama.transfer(null, 1, "4321"));
        System.out.println("Self transfer: " + ama.transfer(ama, 1, "4321"));
        System.out.println("Negative withdrawal: " + ama.withdraw(-1, "4321"));
        try {
            new MoMoWallet("Invalid", "24123", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Invalid", "0241234567", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN caught: " + e.getMessage());
        }
        System.out.println(ama);
        System.out.println(kojo);
        System.out.println("Transaction counts: " + ama.getTransactionCount() + ", " + kojo.getTransactionCount());
    }
}

