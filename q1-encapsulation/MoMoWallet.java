// Name: Matthew Bondzie | Student ID: 22479024 | Question 1
public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (!looksLikePhone(phoneNumber)) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
        }
        if (!looksLikePin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
    }

    private static boolean allDigits(String s) {
        return s.chars().allMatch(Character::isDigit);
    }

    private static boolean looksLikePhone(String s) {
        return s != null && s.length() == 10 && s.startsWith("0") && allDigits(s);
    }

    private static boolean looksLikePin(String s) {
        return s != null && s.length() == 4 && allDigits(s);
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance = balance + amount;
        transactionCount = transactionCount + 1;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false;
        }
        if (amount <= 0) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        transactionCount = transactionCount + 1;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        boolean taken = withdraw(amount, pin);
        if (!taken) {
            return false;
        }
        return to.deposit(amount);
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin) || !looksLikePin(newPin)) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    public String getOwnerName() { return ownerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getBalance() { return balance; }
    public int getTransactionCount() { return transactionCount; }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7, 10);
    }

    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhone() + "): GHS " + String.format("%.2f", balance);
    }
}
