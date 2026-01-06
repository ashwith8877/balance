package Bankbalanace.com.balance;

public class Balance {

    int balance;

    public Balance() {
        this.balance = 0;
    }

    public Balance(int balance) {
        this.balance = balance;
    }

    public void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid Deposit");
        }
        balance += amount;
    }

    public void withdraw(int amount) {
        if (amount <= 0) {
             throw new IllegalArgumentException("Invalid Withdraw");
        } 
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient Balance");
        }
        balance -= amount;
    }

    public int getbalance() {
        return balance;
    }
}
