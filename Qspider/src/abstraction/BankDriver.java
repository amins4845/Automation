package abstraction;

public class BankDriver {
	
	public static void main(String[] args) {
		
		Bank b= new SBI ();   //upcasting of child class
		b.deposit();          //calling abstract method
		b.withdrawn();
		
	}

}
