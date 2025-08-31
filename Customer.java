class Customer{
	String name;
	String ticketType = "Normal";
	
	static int totalTicketsSold = 0;
	
	Customer(String name){
		this.name = name;
		totalTicketsSold++;
	}
	
	Customer(String name, String ticketType){
		this.name = name;
		this.ticketType = ticketType;
		totalTicketsSold++;
	}
	
	static void showTotalTicketsSold(){
		System.out.println("Total tickets sold: " + totalTicketsSold);
	}
	
	public static void main(String args[]){
		Customer Customer1 = new Customer("Rahul");
		Customer Customer2 = new Customer("Pooja", "Premium");
		Customer Customer3 = new Customer("Rahul");
		
		System.out.println("Customer1: Name: " + Customer1.name + ", Ticket: " + Customer1.ticketType);
		System.out.println("Customer2: Name: " + Customer2.name + ", Ticket: " + Customer2.ticketType);
		System.out.println("Customer3: Name: " + Customer3.name + ", Ticket: " + Customer3.ticketType);
		
		showTotalTicketsSold();
	}
	
}