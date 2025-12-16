package Bankbalanace.com.balance;

public class Balance {
	int balance;
	
	
	Balance(int balance){
		
		this.balance = balance;	
	}
	public void deposit(int amount) {
		balance+=amount;
	}
	
	public void withdraw(int amount) {
		
		balance=balance-amount;
	}
	
	public int getbalance() {
		return balance;
	}
	
	public static void main(String[] args) {
		Balance b = new Balance(0);
		
		System.out.println("Inital Balance");
		b.getbalance();
		
		System.out.println("Amount Deposit");
		b.deposit(5000);
		
		System.out.println("After deposited");
		b.getbalance();
		
		System.out.println("Amount withdrawed");
		b.withdraw(2000);
		
		System.out.println("After withdraw");
		b.getbalance();
		
	
		
	}

}
