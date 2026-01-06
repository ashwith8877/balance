package Bankbalanace.com.balance;

public class DivisionNumber {
	String divide(int num) {
		if(num%3==0 && num%5==0) {
			return "fizzbiizz";
		}
		
		if(num%3==0)
			return "fizz";
		
		if(num%5==0)
			return "bizz";
		
		return String.valueOf(num);
	}

	public static Object checkNumber(int i) {
		// TODO Auto-generated method stub
		return null;
	}
	


	
}
