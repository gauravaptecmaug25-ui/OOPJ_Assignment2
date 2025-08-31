class Employee{
	private String name;
	private double salary;
	private int yearsOfService;
	
	static int totalEmployees = 0;
	
	Employee(String name, double salary, int yearsOfService){
		this.name = name;
		this.salary = salary;
		this.yearsOfService = yearsOfService;
		
		totalEmployees++;
	}
	
	void getName(){
		this.name = name;
	}
	
	void getSalary(){
		this.salary = salary;
	}
	
	void getYearsOfService(){
		this.yearsOfService = yearsOfService;
	}
	
	void setName(String name){
		this.name = name;
	}
	
	void getSalary(double salary){
		this.salary = salary;
	}
	
	void getYearsOfService(int yearsOfService){
		this.yearsOfService = yearsOfService;
	}
	
	double calculateBonus(double salary, int yearsOfService){
		double bonus = 0;
		if(yearsOfService > 5){
			bonus = 0.05d*salary;
			return bonus;
		}
		return 0;
	}
	
	static void showTotalEmployees(){
		System.out.println("Total Employees: " + totalEmployees);
	}
	
	public static void main(String args[]){
		Employee Employee1 = new Employee("Ravi", 150000, 6);
		Employee Employee2 = new Employee("Anita", 120000, 3);
		Employee Employee3 = new Employee("Suresh", 100000, 5);
		
		System.out.println("Employee " + Employee1.name + ": " + Employee1.calculateBonus(150000, 6));
		System.out.println("Employee " + Employee2.name + ": " + Employee2.calculateBonus(120000, 3));
		System.out.println("Employee " + Employee3.name + ": " + Employee3.calculateBonus(100000, 5));
		
		showTotalEmployees();
		
	}
}