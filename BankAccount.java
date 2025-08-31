class BankAccount {
    private String name;
    private double balance;
    
    static float interestRate;

    static {
        interestRate = 4.0f; 
    }

    BankAccount(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    String getName() {
        return name;
    }

    double getBalance() {
        return balance;
    }

    void setName(String name) {
        this.name = name;
    }

    void setBalance(double balance) {
        this.balance = balance;
    }

    public static void main(String args[]) {
        BankAccount Account1 = new BankAccount("Rohit", 5000);
        BankAccount Account2 = new BankAccount("Priya", 15000);

        System.out.println("Bank Interest Rate Initialized: " + interestRate + " %");

        System.out.println("Account1 Name: " + Account1.getName() +
                           ", Balance=" + Account1.getBalance() +
                           ", Interest Rate=" + interestRate + " %");

        System.out.println("Account2 Name: " + Account2.getName() +
                           ", Balance=" + Account2.getBalance() +
                           ", Interest Rate=" + interestRate + " %");
    }
}
