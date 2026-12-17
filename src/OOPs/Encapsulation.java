package OOPs;
public class Encapsulation {
    private double balance;

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }
    public static void main(String[] args) {
        Encapsulation account = new Encapsulation();
        account.deposit(1500.50);
        System.out.println("Current Balance: " + account.getBalance());
    }}