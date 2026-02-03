package hasA;

public class MobileDriver {
	
	public static void main(String[] args) {
		
		Mobile m=new Mobile ("Nokia",25000,"Blue");
		
	    System.out.println(m.brand); //from mobile class wll print
	    System.out.println(m.price);
	    System.out.println(m.Colour);
	    
	    m.insert(new Earphone("Realme"));
	    
	    System.out.println(m.e.brand);
	    
	    m.insert(new Earphone("Nokia"));
	    m.remove();
	    m.remove();
	}

}
