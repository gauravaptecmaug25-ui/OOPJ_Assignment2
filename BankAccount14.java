class BankAccount14{
	private String accountHolder;
	private double balance;
	double amount;
	
	static String bankName = "CDAC Bank";
	
	static void displayBankName(){
		System.out.println("Bank Name: " + bankName);
	}
	
	BankAccount14(String accountHolder, double balance, double amount){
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
		BankAccount14.displayBankName();
		BankAccount14 BankAccount1 = new BankAccount14("Ramesh", 50000, 2000);
		BankAccount1.deposit(2000);
		
		System.out.println("Account Holder Name: " + BankAccount1.accountHolder + ", Balance: " + BankAccount1.balance);
		
	}
	
}