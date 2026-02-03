package Encapsulation;

public class BoyDriver {
	
	public static void main(String[]args)
	{
		Boy b=new Boy ("Pinku","Pinki");  ///Object creation with parameterization
		
		System.out.println(b.getname());  //calling the getter method
		System.out.println(b.getgname()); //calling the getter method
		
		b.setgname("Tinki");  ///Changing the gname by using setter method
		
		System.out.println(b.getgname()); //calling the getter method with new gname value
	}

}
