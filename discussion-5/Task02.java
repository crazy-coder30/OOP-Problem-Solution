class Wallet {
    private double balance;

    public Wallet(double balance) {
        this.balance = balance;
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

    public double getBalance() {
        return this.balance;
    }
}

public class Task02 {
    public static void main(String[] args) {
        Wallet w1 = new Wallet(500);
        Wallet w2 = new Wallet(1000);

        w1.deposit(250);
        w2.withdraw(400);

        System.out.println("Wallet 1 balance: " + w1.getBalance());
        System.out.println("Wallet 2 balance: " + w2.getBalance());
    }
}