public class WalletTest {
    private static void show(String label, boolean result) { System.out.println(label + ": " + result); }

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Addo", "0559876543", "5678");
        show("Valid deposit", ama.deposit(2000));
        show("Invalid deposit", ama.deposit(0));
        show("Wrong PIN withdrawal", ama.withdraw(100, "0000"));
        show("Successful withdrawal", ama.withdraw(500, "1234"));
        show("Transfer", ama.transfer(kojo, 300, "1234"));
        show("Withdrawal larger than balance", kojo.withdraw(5000, "5678"));
        show("Top-up before daily-limit test", ama.deposit(5000));
        show("Daily-limit withdrawal", ama.withdraw(5000, "1234"));
        show("Daily limit exceeded", ama.withdraw(1, "1234"));
        show("PIN change", ama.changePin("1234", "4321"));
        try { new MoMoWallet("Invalid", "1234567890", "1111"); }
        catch (IllegalArgumentException e) { System.out.println("Invalid phone caught: " + e.getMessage()); }
        System.out.println(ama);
        System.out.println(kojo);
    }
}
