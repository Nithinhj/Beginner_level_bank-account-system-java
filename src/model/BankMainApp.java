package model;

public class BankMainApp {
	public static void main(String[] args) {
		BankAccount acc=new BankAccount("50123456111", "Nithin", 5000, -5000);
		acc.deposit(6000);
		acc.withdraw(1200);
		acc.withdraw(10000);
		System.out.println(acc.getBalance());
	}

}
