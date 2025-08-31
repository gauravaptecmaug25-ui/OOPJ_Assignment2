class StudentMarksGrades{
	int rollNo;
	String name;
	private int marks;
	
	StudentMarksGrades(int rollNo, String name){
		this.rollNo = rollNo;
		this.name = name;
		this.marks = 0;
	}
	
	int getMarks(){
		return marks;
	}
	
	void setMarks(int marks){
		this.marks = marks;
	}
	
	String calculateGrades(){
		String grade = (marks >= 80) ? "A" :
					   (marks >= 60) ? "B" :
					   (marks >= 40) ? "C" :
					   "Fail";
		return grade;
	}
	
	public static void main(String args[]){
		StudentMarksGrades Student1 = new StudentMarksGrades(1, "Rahul");
		Student1.setMarks(78);
		
		StudentMarksGrades Student2 = new StudentMarksGrades(2, "Shruti");
		Student2.setMarks(35);
		
		System.out.println("Student Rollno: " + Student1.rollNo + ", Student Name: " + Student1.name + ", Student Marks= " + Student1.marks + ", Grade: " + Student1.calculateGrades());
		System.out.println("Student Rollno: " + Student2.rollNo + ", Student Name: " + Student2.name + ", Student Marks= " + Student2.marks + ", Grade: " + Student2.calculateGrades());
		
	}
}