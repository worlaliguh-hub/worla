//Name:Worlali Delanyo Guh
//STUDENT ID:22438434
//Question 1:Encapsulation test- program

public class WalletTest {
    static void show(String label, Object result) {
        System.out.println(label + " -> " + result);
    }

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559876543", "4321");

        System.out.println("--- Deposits ---");
        show("Deposit 6000 into Ama (valid)", ama.deposit(6000));
        show("Deposit -50 into Ama (invalid)", ama.deposit(-50));
        show("Deposit 0 into Ama (invalid)", ama.deposit(0));

        System.out.println("--- Withdrawals ---");
        show("Withdraw 100 with wrong PIN", ama.withdraw(100, "0000"));
        show("Withdraw 200 with correct PIN", ama.withdraw(200, "1234"));
        show("Withdraw 0 with correct PIN", ama.withdraw(0, "1234"));
        show("Withdraw 99999 (more than balance)", ama.withdraw(99999, "1234"));

        System.out.println("--- Transfers ---");
        show("Transfer 300 Ama -> Kofi", ama.transfer(kofi, 300, "1234"));
        show("Transfer to null receiver", ama.transfer(null, 50, "1234"));
        show("Transfer to self", ama.transfer(ama, 50, "1234"));
        show("Transfer with wrong PIN", ama.transfer(kofi, 50, "9999"));

        System.out.println("--- Daily limit (Ama has withdrawn/transferred 500 so far) ---");
        show("Withdraw 4600 (would reach 5100 > 5000)", ama.withdraw(4600, "1234"));
        show("Withdraw 4500 (reaches exactly 5000)", ama.withdraw(4500, "1234"));
        show("Withdraw 1 more (over the limit)", ama.withdraw(1, "1234"));

        System.out.println("--- PIN change ---");
        show("Change PIN with wrong old PIN", ama.changePin("0000", "5555"));
        show("Change PIN to 3 digits", ama.changePin("1234", "555"));
        show("Change PIN 1234 -> 5555", ama.changePin("1234", "5555"));
        show("Old PIN no longer works", ama.withdraw(1, "1234"));

        System.out.println("--- Invalid construction ---");
        try {
            new MoMoWallet("Bad Phone", "1234567890", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught bad phone: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad Phone Length", "024123", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught short phone: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad Pin", "0241234567", "12a4");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught bad PIN: " + e.getMessage());
        }

        System.out.println("--- Final state ---");
        System.out.println(ama);
        System.out.println(kofi);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kofi transactions: " + kofi.getTransactionCount());
    }
}
