package Bankbalanace.com.balance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;
import org.junit.jupiter.api.Nested;

public class TestAccount {
	
	
	@Nested
	class withdrawsufficentbalance{
		@Test
		void suffcientbalance() {
			
			Account ac = new Account(4000);
			ac.withdraw(2000);
			assertEquals(2000, ac.balance);	
		}
	}
	
	@Nested
	class withdrawinsufficentbalance{
		@Test
	    void insufficientBalance() {
	        Account ac = new Account(5000);

	       Assertions. assertThrows(RuntimeException.class, () -> ac.withdraw(5001));
	       }
		}
}
