package Bankbalanace.com.balance;

public class Prime {
	
	
	static String checkPrime(int num) {
		String isPrime="is prime";
		if(num==1) {
			isPrime="not a prime or composite";
		}
		for(int i=2;i<num/2;i++) {
			if(num%i==0) {
				isPrime="is not prime";
				break;
			}
		}
		return isPrime;
	}

}
