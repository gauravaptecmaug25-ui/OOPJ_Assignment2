class StudentFee{
	private String name;
	private String className;
	
	static int tutionFee;
	
	static{
		tutionFee = 30000;
	}
	
	StudentFee(String name, String className){
		this.name = name;
		this.className = className;
	}
	
	String getName(){
		return name;
	}
	String getClassName(){
		return className;
	}
	
	void setName(String name){
		this.name = name;
	}
	void setClassName(String className){
		this.className = className;
	}
	
	public static void main(String args[]){
		StudentFee Student1 = new StudentFee("Anjali", "10th");
		StudentFee Student2 = new StudentFee("Vikram", "12th");
		
		System.out.println("School Tuition Fee Initialized: " + tutionFee);
		System.out.println("Student1: Name=" + Student1.name + ", Class=" + Student1.className + " Tution Fee=" + tutionFee);
		System.out.println("Student2: Name=" + Student2.name + ", Class=" + Student2.className + " Tution Fee=" + tutionFee);
	}
	
}