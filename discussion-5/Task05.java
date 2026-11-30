// Task#05: Utility method addBonus() taking a wallet reference, and the reference-swap check
class Wallet4 {
    private static int counter = 1000;

    private final int id;
    private double balance;
    private String lastWithdrawMode = "NONE";

    public Wallet4() {
        this(0);
    }

    public Wallet4(double initialBalance) {
        this.id = ++counter;
        this.balance = initialBalance;
    }

    public int getId() { return this.id; }
    public double getBalance() { return this.balance; }
    public String getLastWithdrawMode() { return this.lastWithdrawMode; }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }
        this.balance += amount;
    }

    public void withdraw(double amount) {
        withdraw(amount, "NORMAL");
    }

    public void withdraw(double amount, String mode) {
        if (amount <= 0 || amount > this.balance) {
            System.out.println("Withdrawal failed (invalid amount or insufficient funds).");
            return;
        }
        this.balance -= amount;
        this.lastWithdrawMode = mode;
    }
}

public class Task05 {

    // Receives a reference to a wallet, so the caller's object is modified
    static void addBonus(Wallet4 w, double amount) {
        w.deposit(amount);
    }

    // Tries to swap references. This only swaps the LOCAL copies of the references.
    static void swapReferences(Wallet4 x, Wallet4 y) {
        Wallet4 temp = x;
        x = y;
        y = temp;
        System.out.println("  Inside swap: x.id = " + x.getId() + ", y.id = " + y.getId());
    }

    public static void main(String[] args) {
        Wallet4 a = new Wallet4(500);
        Wallet4 b = new Wallet4(1000);

        // addBonus works: the object is shared through the reference
        addBonus(a, 50);
        System.out.println("After addBonus -> A balance: " + a.getBalance()); // 550.0

        // swap check
        System.out.println("Before swap -> a.id = " + a.getId() + ", b.id = " + b.getId());
        swapReferences(a, b);
        System.out.println("After swap  -> a.id = " + a.getId() + ", b.id = " + b.getId());
        // Output is unchanged: Java passes references BY VALUE,
        // so a and b in main() still point to the same wallets.

        // To "swap" you must do it in main() itself (or swap the contents, not possible for the final id)
        Wallet4 temp = a;
        a = b;
        b = temp;
        System.out.println("Swapped in main -> a.id = " + a.getId() + ", b.id = " + b.getId());
    }
}