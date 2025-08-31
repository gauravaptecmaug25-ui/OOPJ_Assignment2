class Employee16{
    private int id;
    private String name;
    private double basicSalary;

    
    private static int counter = 1001;

    Employee16() {
        this.id = counter++;
        this.name = "Unknown";
        this.basicSalary = 20000;
    }
    
    Employee16(String name, double basicSalary) {
        this.id = counter++;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    double getBasicSalary() {
        return basicSalary;
    }
	
	double calculateNetSalary() {
        double hra = 0.10 * basicSalary; 
        double da = 0.05 * basicSalary;   
        double pf = 0.02 * basicSalary;   
        return basicSalary + hra + da - pf;
    }
    void displayEmployee() {
        System.out.println("ID: " + id + ", Name: " + name + ", Basic Salary: " + basicSalary);
    }

    public static void main(String[] args) {
        
        Employee16 emp1 = new Employee16();
        Employee16 emp2 = new Employee16("Ramesh", 35000);

        emp1.displayEmployee();
		System.out.println("Net Salary: " + emp1.calculateNetSalary());

        emp2.displayEmployee();
		System.out.println("Net Salary: " + emp2.calculateNetSalary());

    }
}
