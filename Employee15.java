class Employee15{
    private int id;
    private String name;
    private double basicSalary;

    
    private static int counter = 1001;

    Employee15() {
        this.id = counter++;
        this.name = "Unknown";
        this.basicSalary = 20000;
    }
    
    Employee15(String name, double basicSalary) {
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

    void displayEmployee() {
        System.out.println("ID: " + id + ", Name: " + name + ", Basic Salary: " + basicSalary);
    }

    public static void main(String[] args) {
        
        Employee15 emp1 = new Employee15();
        Employee15 emp2 = new Employee15("Ramesh", 35000);

        emp1.displayEmployee();
        emp2.displayEmployee();
    }
}
