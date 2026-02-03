package Assignments;

import java.util.Scanner ;

public class Switch {

	public static void main (String[]args)
	{
		Scanner s=new Scanner (System.in);
		
		System.out.println("Enter the Name of the Day");
		
		String day=s.next();
		
		switch(day)
		
		{
		case "Monday","Wednsday","monday":
		{
			System.out.println("Study Java");
		}
		break;
	
		case "Tuesday","Friday":
		{
			System.out.println("Study SQL");
		}
		break;
			
		
		case "Thursday":
		{
			System.out.println("Study English");
		}
		break;
	
		
		case "Saturday":
		{
			System.out.println("Study Maths");
		}
		break;
		
		default:
		{
			System.out.println("Take Rest");
		}
		
		
		}
		
	}
}
