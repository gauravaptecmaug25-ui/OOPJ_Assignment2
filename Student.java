class Student{
	private String name;
	private int marks;
	
	static int totalStudents = 0;
	
	Student(String name, int marks){
		this.name = name;
		this.marks = marks;
		
		totalStudents++;
	}
	
	void getName(){
		this.name = name;
	}
	void getMarks(){
		this.marks = marks;
	}
	
	void setName(String name){
		this.name = name;
	}
	void setMarks(int marks){
		this.marks = marks;
	}
	
	boolean isPassed(int marks){
		if(marks >= 35){
			return true;
		}
		return false;
	}
	
	static void showAllStudents(){
		System.out.println("Total students: " + totalStudents);
	}
	
	public static void main(String args[]){
		Student Student1 = new Student("Rahul", 78);
		Student Student2 = new Student("Pooja", 34);
		Student Student3 = new Student("Amit", 65);
		
		System.out.println("Student " + Student1.name + " Passed? " + Student1.isPassed(78));
		System.out.println("Student " + Student2.name + " Passed? " + Student2.isPassed(34));
		System.out.println("Student " + Student3.name + " Passed? " + Student3.isPassed(65));
		
		showAllStudents();
	}
}