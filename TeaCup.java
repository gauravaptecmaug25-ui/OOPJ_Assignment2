import java.util.Scanner;

class TeaCup{
	private String teaType;
	
	static int totalCups = 0;
	
	TeaCup(String teaType){
		this.teaType = teaType;
		totalCups++;
	}
	
	void getTeaType(String cupName){
		System.out.println(cupName + " type: " + teaType);
	}
	
	
	static void showTotalCups(){
		System.out.println("Total cups made: " + totalCups);
	}
	
	public static void main(String args[]){
		TeaCup Cup1 = new TeaCup("Masala Tea");
		Cup1.getTeaType("Cup1");
		
		TeaCup Cup2 = new TeaCup("Green Tea");
		Cup2.getTeaType("Cup2");
		
		TeaCup Cup3 = new TeaCup("Ginger Tea");
		Cup3.getTeaType("Cup3");
		
		showTotalCups();
	}
}
