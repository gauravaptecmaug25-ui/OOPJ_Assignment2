class Mobile{
	private String model;
	
	static int totalMobiles = 0;
	
	Mobile(String model){
		this.model = model;
		totalMobiles++;
	}
	
	void getMobileModel(String mobileName){
		System.out.println(mobileName + " model: " + this.model);
	}
	
	static void showTotalMobiles(){
		System.out.println("Total Mobiles in stock is: " + totalMobiles);
	}
	
	public static void main(String args[]){
		Mobile Mobile1 = new Mobile("Samsung Galaxy M32");
		Mobile1.getMobileModel("Mobile1");
		
		Mobile Mobile2 = new Mobile("Redmi Note 12");
		Mobile2.getMobileModel("Mobile2");
		
		showTotalMobiles();
	}
}