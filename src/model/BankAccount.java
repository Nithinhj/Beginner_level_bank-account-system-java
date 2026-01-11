package model;

public class BankAccount {
	private String accountNumberString;
	private String accountHolderName;
	private double balence;
	private double overdraft;
	
	public BankAccount( String accountNumberString,String accountHolderName,double balence,double overdraft) {
		this.accountHolderName=accountHolderName;
		this.accountNumberString=accountNumberString;
		this.balence=balence;
		this.overdraft=overdraft;
		
	}
	public void deposit(double amount) {
		if(amount<=0) {
			System.out.println("Amount cannot be lesser than 0");
			return;

		}
		else {
			balence=balence+amount;
			System.out.println(amount+" Has been deposited successfully");

		}
	}
	public void withdraw(double amount) {
		if (amount<=0) {
			System.out.println("witthdrawing amount must be larger than 0");

			return;
		}
		if(balence-amount<overdraft) {
			System.out.println("OverDraft limit is exceeded...");
			return;

		}
		balence=balence-amount;
		System.out.println(amount+" withdrawn successfull !..");

	}
	public double getBalance() {
		return balence;
	}
	
	

}
