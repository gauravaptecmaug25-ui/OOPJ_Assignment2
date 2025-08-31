class StudentMarks{
	int rollNo;
	String name;
	private int marks;
	
	StudentMarks(int rollNo, String name){
		this.rollNo = rollNo;
		this.name = name;
		this.marks = marks;
	}
	
	int getMarks(){
		return marks;
	}
	
	void setMarks(int marks){
		this.marks = marks;
	}
	
	public static void main(String args[]){
		StudentMarks Student1 = new StudentMarks(1, "Rahul");
		Student1.setMarks(78);
		
		System.out.println("Student Rollno: " + Student1.rollNo + ", Student Name: " + Student1.name + ", Student Marks= " + Student1.marks);
	}
}