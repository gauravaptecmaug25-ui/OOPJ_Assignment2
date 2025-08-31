class Passenger{
	String name;
	int age;
	String seatType = "General";
	
	static int totalTicketsBooked = 0;
	
	Passenger(String name, int age){
		this.name = name;
		this.age = age;
		totalTicketsBooked++;
	}
	
	Passenger(String name, int age, String seatType){
		this.name = name;
		this.age = age;
		this.seatType = seatType;
		totalTicketsBooked++;
	}
	
	static void showTotalTicketsBooked(){
		System.out.println("Total passengers booked: " + totalTicketsBooked);
	}
	
	public static void main(String args[]){
		Passenger Passenger1 = new Passenger("Ravi", 25);
		Passenger Passenger2 = new Passenger("Anita", 30, "AC Sleeper");
		Passenger Passenger3 = new Passenger("Suresh", 40);
		
		System.out.println("Passenger1 Name: " + Passenger1.name + ", Age: " + Passenger1.age + ", Seat: " + Passenger1.seatType);
		System.out.println("Passenger2 Name: " + Passenger2.name + ", Age: " + Passenger2.age + ", Seat: " + Passenger2.seatType);
		System.out.println("Passenger3 Name: " + Passenger3.name + ", Age: " + Passenger3.age + ", Seat: " + Passenger3.seatType);
		
		showTotalTicketsBooked();
	
	}
}