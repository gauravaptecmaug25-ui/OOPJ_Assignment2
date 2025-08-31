class BankAccount12{
	private String accountHolder;
	private double balance;
	
	BankAccount12(String accountHolder, double balance){
		this.accountHolder = accountHolder;
		this.balance = balance;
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
	
	public static void main(String args[]){
		BankAccount12 BankAccount1 = new BankAccount12("Ramesh", 50000);
		
		System.out.println("Account Holder Name: " + BankAccount1.accountHolder + ", Balance: " + BankAccount1.balance);
		
	}
	
}