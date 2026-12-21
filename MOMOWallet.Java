//Name: Worlali Delanyo guh
//Student ID: 22438434
//Question 1: Encapsulation (Mobile Money Wallet)

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    // Everything is private: outside code can only act through the methods below.
    private final String ownerName;
    private final String phoneNumber;   // final: can never change after construction
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (ownerName == null || ownerName.isBlank()) {
            throw new IllegalArgumentException("Owner name is required.");
        }
        if (!isValidPhone(phoneNumber)) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0.");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    // ---- validation helpers (private: internal detail) ----
    private static boolean isValidPhone(String p) {
        return p != null && p.matches("0\\d{9}");
    }

    private static boolean isValidPin(String p) {
        return p != null && p.matches("\\d{4}");
    }

    private boolean pinMatches(String attempt) {
        return attempt != null && this.pin.equals(attempt);
    }

    private static boolean isValidAmount(double amount) {
        return amount > 0 && !Double.isNaN(amount) && !Double.isInfinite(amount);
    }

    // ---- operations ----
    public boolean deposit(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!pinMatches(pin)) return false;
        if (!isValidAmount(amount)) return false;
        if (amount > balance) return false;
        if (withdrawnToday + amount > DAILY_LIMIT) return false;
        balance -= amount;
        withdrawnToday += amount;   // transfers go through here, so they count too
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) return false;
        if (!withdraw(amount, pin)) return false;   // reuses all withdraw rules
        to.deposit(amount);                         // cannot fail: amount already validated
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pinMatches(oldPin) || !isValidPin(newPin)) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    // ---- getters only (no setBalance, no getPin) ----
    public String getOwnerName() { return ownerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getBalance() { return balance; }
    public int getTransactionCount() { return transactionCount; }

    // 0241234567 -> 024****567 (first 3 digits, 4 stars, last 3 digits)
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}
