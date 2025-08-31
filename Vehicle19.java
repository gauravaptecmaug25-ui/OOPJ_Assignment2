class Vehicle19{
	private String regNo;
	private String ownerName;
	private String vehicleType;
	
	static int vehicleCount = 0;
	
	static{
		System.out.println("Welcome to CDAC Vehicle Registration Portal");
	}
	
	Vehicle19(String ownerName, String vehicleType){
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
		
		Vehicle19 v1 = new Vehicle19("Garry", "Sedan");
		Vehicle19 v2 = new Vehicle19("Sushi", "SUV");
		
		System.out.println("Registration Number: " + v1.getRegNo() + ", Vehicle Owner: " + v1.getOwnerName() + ", Vehicle Type: " + v1.getVehicleType());
		System.out.println("Registration Number: " + v2.getRegNo() + ", Vehicle Owner: " + v2.getOwnerName() + ", Vehicle Type: " + v2.getVehicleType());
		
	}
}