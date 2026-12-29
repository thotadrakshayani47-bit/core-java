package mani;
class InsufficientBalanceException extends Exception{
	InsufficientBalanceException(String message){
		super(message);
	}
}
public class mani {
	static void withdraw(int balance,int amount) throws InsufficientBalanceException{
		if(amount>balance) {
			throw new InsufficientBalanceException(
				"InsufficientBalance");
			}
			System.out.println("Withdraw complete");
}
		public static void main(String[] args) {
			int balance=1000;
			try {
				withdraw(balance,5000);			
		}
		catch(InsufficientBalanceException e) {
			System.out.println(e.getMessage());
		}
	}
}

