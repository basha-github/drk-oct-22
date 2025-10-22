
public class ATM {

	public static void main(String[] args) {
		
		
		Account ramuAcc = new Account(10000,"Ramu");
		Account johnAcc = new Account(13000,"John");
		
		Bank sbiBank = new Bank();
		
		sbiBank.checkBalance(ramuAcc);
		sbiBank.deposit(ramuAcc, 5000);
		sbiBank.checkBalance(johnAcc);
		sbiBank.withDraw(ramuAcc, 3500);
		sbiBank.checkBalance(ramuAcc);
		

	}

}
