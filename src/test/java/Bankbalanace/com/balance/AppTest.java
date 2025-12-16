package Bankbalanace.com.balance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AppTest {
	Balance b;
	@BeforeEach

	void setup() {
		b = new Balance(0);
	}
	
    @Test
    void testInitialBalance() {
      
        assertEquals(0, b.getbalance());
    }
    
    @Test
    void testDeposit() {
    
        b.deposit(5000);
        assertEquals(5000, b.getbalance());
    }

    @Test
    void testWithdraw() {
    	b.deposit(5000);
        b.withdraw(2000);
        assertEquals(3000, b.getbalance());
    }
}
