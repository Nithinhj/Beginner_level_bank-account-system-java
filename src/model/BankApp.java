package model;

public class BankApp {
	public static void main(String[] args) {
		BankAccount account=new BankAccount("123456", "Nithin", 5000);
		account.deposit(500);
		account.withdraw(1);
		System.out.println(account.getBalence());

	}

}
