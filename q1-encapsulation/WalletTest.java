/*
 * Name: Kingsley Edudzi Gbeve
 * Student ID: 22454428
 * Question: Q1 - Encapsulation
 */
public class WalletTest {

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Asare", "0559876543", "5678");

        System.out.println("Q1: MOBILE MONEY WALLET TEST");
        System.out.println("Valid deposit of GHS 6000: " + ama.deposit(6000.00));
        System.out.println("Invalid deposit of GHS 0: " + ama.deposit(0.00));
        System.out.println("Withdrawal with wrong PIN: " + ama.withdraw(500.00, "0000"));
        System.out.println("Successful withdrawal of GHS 500: " + ama.withdraw(500.00, "1234"));
        System.out.println("Transfer of GHS 700 to Kojo: " + ama.transfer(kojo, 700.00, "1234"));
        System.out.println("Transfer to null wallet: " + ama.transfer(null, 100.00, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 100.00, "1234"));
        System.out.println("Withdrawal larger than balance: " + ama.withdraw(6000.00, "1234"));
        System.out.println("Withdrawal that exceeds daily limit: " + ama.withdraw(4000.00, "1234"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));
        System.out.println("Old PIN rejected after change: " + ama.withdraw(100.00, "1234"));
        System.out.println("New PIN accepted: " + ama.withdraw(100.00, "4321"));

        try {
            new MoMoWallet("Invalid Owner", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }

        System.out.println("\nWallets at the end:");
        System.out.println(ama);
        System.out.println(kojo);
        System.out.println("Ama's transaction count: " + ama.getTransactionCount());
        System.out.println("Kojo's transaction count: " + kojo.getTransactionCount());
    }
}
