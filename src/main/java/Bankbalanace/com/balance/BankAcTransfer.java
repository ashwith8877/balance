package Bankbalanace.com.balance;

public class BankAcTransfer {
	 String name;
	 int balance;
	
	BankAcTransfer(String name,int balance){
		this.name = name;
		this.balance = balance;
	}
	
	void transfer(BankAcTransfer receiver,int amount) {
		this.balance -=amount;
		receiver.balance +=amount;
	}
	
	void insufficientbalance(int amount) {
		
		if(amount>balance) {
			throw new IllegalArgumentException("Invalid Balance");
		}
			
	}
}
