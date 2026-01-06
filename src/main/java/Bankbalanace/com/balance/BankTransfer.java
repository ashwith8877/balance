package Bankbalanace.com.balance;

public class BankTransfer {
	private String name;
	private double balance;
	
	public BankTransfer(String name,double balance) {
		this.name = name;
		this.balance = balance;
	}
	
	public void transfer(BankTransfer receiver,double amount) {
		balance-=amount;
		receiver.balance+=amount;
	}
	public static void main(String[] args) {
		
		BankTransfer owner = new BankTransfer("ashwith",5000);
		BankTransfer receiver = new BankTransfer("manohar",2000);
		
		owner.transfer(receiver, 2000);
		
		System.out.println(receiver.balance);
		
		System.out.println(owner.balance);
	}

}
