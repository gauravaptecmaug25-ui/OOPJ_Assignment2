class BankAccount13{
	private String accountHolder;
	private double balance;
	double amount;
	
	BankAccount13(String accountHolder, double balance, double amount){
		this.accountHolder = accountHolder;
		this.balance = balance;
		this.amount = amount;
	}
	
	String getAccountHolder(){
		return accountHolder;
	}
	double getBalance(){
		return balance;
	}
	
	void setAccountHolder(String accountHolder){
		this.accountHolder = accountHolder;
	}
	void setBalance(double balance){
		this.balance = balance;
	}
	
	double deposit(double amount){
		balance = balance + amount;
		return balance;
	}
	
	double withdraw(double amount){
		balance = balance - amount;
		return balance;
	}
	
	public static void main(String args[]){
		BankAccount13 BankAccount1 = new BankAccount13("Ramesh", 50000, 2000);
		BankAccount1.deposit(2000);
		
		BankAccount13 BankAccount2 = new BankAccount13("Suresh", 30000, 20000);
		BankAccount2.withdraw(20000);
		
		System.out.println("Account Holder Name: " + BankAccount1.accountHolder + ", Balance: " + BankAccount1.balance);
		System.out.println("Account Holder Name: " + BankAccount2.accountHolder + ", Balance: " + BankAccount2.balance);
		
	}
	
}