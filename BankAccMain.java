
public class BankAccMain {
	
	public static void main(String[] args) {
		
		
		BankAccount  abdulAcc = new BankAccount(12345,"Abdul","FRT2345767",
				9845098450l,5000);
		
		abdulAcc.deposit(15000);
		abdulAcc.checkBalance();
		abdulAcc.withDraw(37000);
		abdulAcc.checkBalance();
		
	}

}
