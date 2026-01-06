package Bankbalanace.com.balance;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TestDivisionNumber {
	
	@Test
	void shouldreturnfizzbuzztest() {
		assertEquals("fizzbuzz",DivisionNumber.checkNumber(5));
	}
	
	void shouldreturnfizztest() {
		assertEquals("fizz",DivisionNumber.checkNumber(3));
	}
	
	void shouldreturnbuzz() {
		assertEquals("buzz",DivisionNumber.checkNumber(5));
	}
	
	void shouldreturnanynumber() {
		
	}
}
