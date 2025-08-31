class Book17{
	private int bookId;
	private String title;
	private String author;
	
	Book17(int bookId, String title, String author){
		this.bookId = bookId;
		this.title = title;
		this.author = author;
	}
	
	int getBookId(){
		return bookId;
	}
	String getTitle(){
		return title;
	}
	String getAuthor(){
		return author;
	}
	
	void setBookId(int bookId){
		this.bookId = bookId;
	}
	void setTitle(String title){
		this.title = title;
	}
	void setAuthor(String author){
		this.author = author;
	}
}

class Library{
	String libraryName;
	
	static int totalBooks = 0;
	
	Library(String libraryName){
		this.libraryName = libraryName;
	}
	
	void addBook(Book17 b){
		totalBooks++;
		System.out.println("Books Added: " + b.getTitle() + " by " + b.getAuthor());
	}
	
	void displayBooks(){
		System.out.println("Total Books in Library: " + totalBooks);
	}
	
	public static void main(String args[]){
		Library lib = new Library("City Library");
		
		Book17 b1 = new Book17(101, "Java Programming", "James Gosling");
		Book17 b2 = new Book17(102, "Let us C", "Yashvant Kanitkar");
		
		lib.addBook(b1);
		lib.addBook(b2);
		
		lib.displayBooks();
		
	}
}