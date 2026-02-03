package Assignments;

import java.util.Scanner;

public class Positivenegativezero {
	
public static void main (String []args) {
		
	Scanner s= new Scanner (System.in);
	
	System.out.println ("Enter the number:");
	
	int a=s.nextInt();
	
	if (a>0)
	{
		System.out.println("Entered number is Positive number");
		
	}
	else if (a<0)
	{
		System.out.println("Entered number is negative number");
	}
	
	else 
	{
		System.out.println("Entered number is Zero");
	}
	
	}

	
	
}
