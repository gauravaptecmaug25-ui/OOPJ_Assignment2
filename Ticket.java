class Ticket{
	int ticketNo;
	String passengerName;
	
	static int counter = 5001;
	
	Ticket(String passengerName){
		this.ticketNo = counter++;
		this.passengerName = passengerName;
	}
	
	void displayTicket(){
		System.out.println("Ticket Number: " + ticketNo + ", Passenger Name: " + passengerName);
	}
	
	public static void main(String args[]){
		Ticket passenger1 = new Ticket("Rahul");
		passenger1.displayTicket();
		
		Ticket passenger2 = new Ticket("Priya");
		passenger2.displayTicket();
		
		Ticket passenger3 = new Ticket("Amit");
		passenger3.displayTicket();
	}
}