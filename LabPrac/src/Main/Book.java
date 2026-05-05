package Main;

public class Book {
	
	private boolean borrowed; //true borrowed, false returned
	
	public Book() {
		borrowed = false;
	}
	
	public boolean isBorrowed() {
		return borrowed;
	}
	
	public void borrow() {
		borrowed = true;
	}
	
	public void returnBook() {
		borrowed = false;
	}
}
