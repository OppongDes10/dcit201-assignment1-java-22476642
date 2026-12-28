// Model solution - Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Deposit 8000: " + ama.deposit(8000));
        System.out.println("Deposit -50: " + ama.deposit(-50));
        System.out.println("Withdraw, wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 1000: " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Transfer to self: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Withdraw more than balance: " + kofi.withdraw(2000, "5678"));
        System.out.println("Break daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("Change PIN, wrong old: " + ama.changePin("0000", "4321"));
        System.out.println("Change PIN, bad new: " + ama.changePin("1234", "12"));
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));
        try {
            new MoMoWallet("Bad", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        System.out.println(ama + " | transactions: " + ama.getTransactionCount());
        System.out.println(kofi + " | transactions: " + kofi.getTransactionCount());
    }
}