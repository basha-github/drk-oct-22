
public class Bank {
	
	
	
	void checkBalance(Account acct) {
		System.out.println(acct.getName()+"   avl balance...."+acct.amt);
	}
	
	void withDraw(Account acct,int amt) {
		
		if(amt < acct.amt) {
			acct.amt = acct.amt - amt;
			System.out.println("sucessfully withdrawn amt...."+amt
					+" from account..."+acct.getName());
		}
		else {
			System.out.println("insufficient funds..."+acct.getName());
		}
		
	}
	
	
	void deposit(Account account,int amt)
	{
		
		account.amt = account.amt +amt;
		System.out.println("successfully deposited amt...."+amt
				+" on account..."+account.getName());
		
	}
}
