package Bankbalanace.com.balance;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class PrimeTest {
	

		@Test
		public void isPrimeTest() {
			assertEquals("is prime", Prime.checkPrime(7));
		}
		@Test
		public void isNotPrimeTest() {
			assertEquals("is not prime", Prime.checkPrime(10));
		}
		@Test 
		public void isPrimeTestFor1() {
			assertEquals("not a prime or composite", Prime.checkPrime(1));
		}
	
}
