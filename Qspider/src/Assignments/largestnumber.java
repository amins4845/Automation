package Assignments;

import java.util.Scanner ;

public class largestnumber {
	
	public static void main (String[]args) 
	{
		Scanner s=new Scanner (System.in);
		
		System.out.println("Enter the number");
		
		int a=s.nextInt();
		int b=s.nextInt();
		int c=s.nextInt();
		
		if (a>b && a>c)
		{
			System.out.println (a+" is the largest number amongs the three inputs");
		}
		else if (b>c)
		{
			System.out.println (b+" is the largest number amongs the three inputs");
		}
		
		else 
		{
			System.out.println (c+" is the largest number amongs the three inputs");
		}
		
	}
	
	
	

}
