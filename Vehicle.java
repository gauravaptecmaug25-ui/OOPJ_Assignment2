class Vehicle{
	private String regNo;
	private String ownerName;
	private String vehicleType;
	
	static int vehicleCount = 0;
	
	Vehicle(String ownerName, String vehicleType){
		this.regNo = "MH-2025-" + vehicleCount++;
		this.ownerName = ownerName;
		this.vehicleType = vehicleType;
	}
	
	String getRegNo(){
		return regNo;
	}
	String getOwnerName(){
		return ownerName;
	}
	String getVehicleType(){
		return vehicleType;
	}
	
	public static void main(String args[]){
		Vehicle v1 = new Vehicle("Garry", "Sedan");
		Vehicle v2 = new Vehicle("Sushi", "SUV");
		
		System.out.println("Registration Number: " + v1.getRegNo() + ", Vehicle Owner: " + v1.getOwnerName() + ", Vehicle Type: " + v1.getVehicleType());
		System.out.println("Registration Number: " + v2.getRegNo() + ", Vehicle Owner: " + v2.getOwnerName() + ", Vehicle Type: " + v2.getVehicleType());
		
	}
}