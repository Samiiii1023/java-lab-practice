package Main;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Library lib = new Library();
		
		lib.borrow(3);
		lib.borrow(3);
    	lib.returnBook(3);
		lib.returnBook(3);
		lib.borrow(11);
		
	}

}
