package Class1;

class DigitalWallet {
    private String ownerName;
    private double balance; // Private: Direct access band

    public DigitalWallet(String ownerName, double initialBalance) {
        this.ownerName = ownerName;
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        }
    }

    // Safe method to add money
    public void addMoney(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " added. Updated Balance: ₹" + balance);
        } else {
            System.out.println("Error: Invalid amount!");
        }
    }

    // Safe method to pay
    public void payBill(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Bill paid: ₹" + amount + ". Remaining Balance: ₹" + balance);
        } else {
            System.out.println("Payment Failed: Insufficient balance!");
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        DigitalWallet myWallet = new DigitalWallet("Rahul", 500);

        myWallet.addMoney(-100);
        myWallet.addMoney(300);
        myWallet.payBill(1000);
        myWallet.payBill(450);
    }
}


