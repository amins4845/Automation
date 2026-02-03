package isA;

public class NewProductDriver {

	public static void main(String[] args) {
		
		NewProduct n=new Tshirt("Round Neck","Yellow",42);
		
		System.out.println(n.name);
		System.out.println(n.color);
	//  System.out.println(n.size); //Parent type reference cannot access the child member
		
		Tshirt t=(Tshirt)n;    //Performing downcasting using Typecast operator
		
		System.out.println(t.size);
		System.out.println(t.name);
		System.out.println(t.color);
		
		
	}
}
