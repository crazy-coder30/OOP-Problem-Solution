class Wallet3 {
    private static int counter = 1000;

    private final int id;
    private double balance;
    private String lastWithdrawMode = "NONE";

    public Wallet3() {
        this(0);
    }

    public Wallet3(double initialBalance) {
        this.id = ++counter;
        this.balance = initialBalance;
    }

    public int getId() {
        return this.id;
    }
    public double getBalance() {
        return this.balance;
    }
    public String getLastWithdrawMode() {
        return this.lastWithdrawMode;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
        }
        else{
            this.balance += amount;
        }
    }

    public void withdraw(double amount) {
        withdraw(amount, "NORMAL");
    }

    public void withdraw(double amount, String mode) {
        if (!mode.equals("ATM") && !mode.equals("ONLINE") && !mode.equals("NORMAL")) {
            System.out.println("Invalid mode: " + mode);
            return;
        }
        if (amount <= 0 || amount > this.balance) {
            System.out.println("Withdrawal failed !(invalid amount or insufficient funds).");
            return;
        }
        this.balance -= amount;
        this.lastWithdrawMode = mode;
    }
}

public class Task04 {
    public static void main(String[] args) {
        Wallet3 w = new Wallet3(1000);
        System.out.println("Last mode: " + w.getLastWithdrawMode());

        w.withdraw(250);                 // normal
        System.out.println("Balance: " + w.getBalance() + ", last mode: " + w.getLastWithdrawMode());

        w.withdraw(225, "ATM");
        System.out.println("Balance: " + w.getBalance() + ", last mode: " + w.getLastWithdrawMode());

        w.withdraw(175, "ONLINE");
        System.out.println("Balance: " + w.getBalance() + ", last mode: " + w.getLastWithdrawMode());
    }
}