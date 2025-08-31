class Book{
	private String title;
	private String author;
	private boolean issued;
	
	static int totalIssuedBook = 0;
	
	Book(String title, String author, boolean issued){
		this.title = title;
		this.author = author;
		this.issued = issued;
		
		if(issued){
			totalIssuedBook++;
		}
	}
	
	void getTitle(){
		this.title = title;
	}
	void getAuthor(){
		this.author = author;
	}
	
	void setTitle(String title){
		this.title = title;
	}
	void setAuthor(String author){
		this.author = author;
	}
	
	boolean isIssued(){
		return issued;
	}
	
	static void showTotalBooks(){
		System.out.println("Total books issued: " + totalIssuedBook); 
	}
	
	public static void main(String args[]){
		Book Book1 = new Book("Harry Potter", "J.K. Rowling", true);
		Book Book2 = new Book("Five Point Someone", "Chetan Bhagat", false);
		Book Book3 = new Book("Rich Dad Poor Dad", "Robert Kiyosaki", true);
		
		System.out.println("Book1 issued? " + Book1.isIssued());
        System.out.println("Book2 issued? " + Book2.isIssued());
        System.out.println("Book3 issued? " + Book3.isIssued());
		
		showTotalBooks();
	}
}