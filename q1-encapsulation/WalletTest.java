// Name: Matthew Bondzie | Student ID: 22479024 | Question 1
public class WalletTest {
    static void show(String action, boolean worked) {
        System.out.printf("%-58s %s%n", action, worked ? "succeeded" : "failed");
    }

    public static void main(String[] args) {
        MoMoWallet nii = new MoMoWallet("Nii Armah", "0277001122", "3141");
        MoMoWallet selase = new MoMoWallet("Selase Dzifa", "0597881234", "2718");

        System.out.println("[Deposits]");
        show("Nii deposits 1800", nii.deposit(1800));
        show("Nii deposits 0", nii.deposit(0));
        show("Nii deposits -75", nii.deposit(-75));

        System.out.println("[Withdrawals]");
        show("Nii withdraws 100 using PIN 9999", nii.withdraw(100, "9999"));
        show("Nii withdraws 200 using PIN 3141", nii.withdraw(200, "3141"));
        show("Nii withdraws 5000 (more than the balance)", nii.withdraw(5000, "3141"));

        System.out.println("[Transfers]");
        show("Nii sends 350 to Selase", nii.transfer(selase, 350, "3141"));
        show("Nii sends 50 to himself", nii.transfer(nii, 50, "3141"));
        show("Nii sends 50 to null", nii.transfer(null, 50, "3141"));
        show("Selase withdraws 900 (she only has 350)", selase.withdraw(900, "2718"));

        System.out.println("[Daily limit " + MoMoWallet.DAILY_LIMIT + "]");
        nii.deposit(8000);
        System.out.println("Nii has taken out 550 so far and holds GHS " + nii.getBalance());
        show("Nii withdraws 4500 (would make 5050)", nii.withdraw(4500, "3141"));
        show("Nii withdraws 4450 (makes exactly 5000)", nii.withdraw(4450, "3141"));
        show("Nii withdraws 1 more", nii.withdraw(1, "3141"));
        show("Nii sends 20 to Selase (transfers count too)", nii.transfer(selase, 20, "3141"));

        System.out.println("[PIN change]");
        show("Change PIN, wrong old PIN", nii.changePin("0000", "6060"));
        show("Change PIN to 5 digits", nii.changePin("3141", "60601"));
        show("Change PIN to 6060", nii.changePin("3141", "6060"));

        System.out.println("[Invalid wallets]");
        try {
            new MoMoWallet("Short", "02770011", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("No leading zero", "2770011220", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Letters", "02770011xx", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad PIN", "0277001133", "99");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("[Final]");
        System.out.println(nii + "  (transactions: " + nii.getTransactionCount() + ")");
        System.out.println(selase + "  (transactions: " + selase.getTransactionCount() + ")");
    }
}
