public class Task01 {

    static double deposit(double balance, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return balance;
        }
        return balance + amount;
    }

    static double withdraw(double balance, double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Withdrawal failed !(invalid amount or insufficient funds).");
            return balance;
        }
        return balance - amount;

    }

    public static void main(String[] args) {
        double balance_1 = 500;
        double balance_2 = 1000;

        balance_1 = deposit(balance_1, 250);
        balance_2 = withdraw(balance_2, 400);

        System.out.println("Wallet 1 balance: " + balance_1);
        System.out.println("Wallet 2 balance: " + balance_2);

        balance_1 = withdraw(balance_1, 5000);
        System.out.println("Wallet 1 balance: " + balance_1);
    }
}