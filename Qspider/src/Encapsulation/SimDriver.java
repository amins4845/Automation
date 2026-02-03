package Encapsulation;

public class SimDriver {
	
	public static void main(String[] args) {
		
		Sim s=new Sim (9975603515l,"Airtel",299);
		
		System.out.println(s.getnumber());
		
		System.out.println(s.getserviceprovider());
		
		s.setserviceprovider("Jio");
		
		System.out.println(s.getserviceprovider());
		
		System.out.println(s.getplan());
		
		s.setplan(349);
		
		System.out.println(s.getplan());
		
	}
	
}
