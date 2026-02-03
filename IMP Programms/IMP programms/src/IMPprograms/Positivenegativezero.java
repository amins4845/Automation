package IMPprograms;

import java.util.Scanner;


public class Positivenegativezero {
	
	public static void main(String[] args) {
		
		Scanner s=new Scanner (System.in);
		
		System.out.println("Enter the number");
		
		int a=s.nextInt() ;
		
		if (a>0) 
		{
			System.out.println(a+" "+"Is Positive Number");
			
		}
		else if (a<0)
		{
			System.out.println(a+" "+"Is Negative Number");
		}
		else 
		{
			System.out.println(a+" "+"Is a Zero number ");
		}
	}

}
