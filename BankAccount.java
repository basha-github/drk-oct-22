
public class BankAccount {
	
	
	int acctNo;
	String name;
	String aadhar;
	long mobile;
	int amt;
	
	public BankAccount() {
	
		
	}

	public BankAccount(int acctNo, String name, String aadhar, 
			long mobile, int amt) {
		super();
		this.acctNo = acctNo;
		this.name = name;
		this.aadhar = aadhar;
		this.mobile = mobile;
		this.amt = amt;
	}
	
	void withDraw(int money) {
		if(money <=this.amt) {// 5000< 20000
			this.amt = this.amt - money;
			System.out.println("successfully withdrawn amt...."+money);
		
		}
		else {
			System.out.println("insufficient balance....");
		}
		
	}
	
	void checkBalance() {
		System.out.println("avl balance--->"+this.amt);
	}
	
	void deposit(int money)
	{
		if(money > 0) {
			this.amt = this.amt + money;
			System.out.println("successfully deposited amt...."+money);
		
		}
		else {
			System.out.println("invalid amt");
		}
	}
	
	

}
