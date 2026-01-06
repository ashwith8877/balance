package Bankbalanace.com.balance;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TestTransfer {
	
	@Test
	public void TestTransferingAmount() {
		BankAcTransfer sender = new BankAcTransfer("ashwith",5000);
		BankAcTransfer receiver = new BankAcTransfer("onju",2000);
		
		sender.transfer(receiver,500);
		assertEquals(4500,sender.balance);
		assertEquals(2500,receiver.balance);
		
	}
	
	public void TestTransferInsufficientBalance() {
		
	}

	
}
