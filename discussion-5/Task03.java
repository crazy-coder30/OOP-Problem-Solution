
class Wallet2 {
    private static int counter = 1000;

    private final int id;
    private double balance;

    public Wallet2() {
        this(0);
    }

    public Wallet2(double initBalance) {
        this.id = ++counter;
        this.balance = initBalance;
    }

    public int getId() {
        return this.id;
    }

    public double getBalance() {
        return this.balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }
        else{
            this.balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0 || amount > this.balance) {
            System.out.println("Withdrawal failed (invalid amount or insufficient funds).");
            return;
        }
        else{

            this.balance -= amount;
        }
    }
}

public class Task03 {
    public static void main(String[] args) {
        Wallet2 a = new Wallet2();
        Wallet2 b = new Wallet2(750);
        Wallet2 c = new Wallet2(1200);

        System.out.println("Wallet A -> id: " + a.getId() + ", balance: " + a.getBalance());
        System.out.println("Wallet B -> id: " + b.getId() + ", balance: " + b.getBalance());
        System.out.println("Wallet C -> id: " + c.getId() + ", balance: " + c.getBalance());
    }
}