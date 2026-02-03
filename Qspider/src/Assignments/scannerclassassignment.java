package Assignments;

import java.util.Scanner;

public class scannerclassassignment {
	
	public static void assign1 ()
	{
		Scanner n= new Scanner (System.in);
		
		System.out.println("Enter your name:");
		
		String name= n.next();
		 
		System.out.println("Enter your age:");
		
		int age = n.nextInt();
		
		System.out.println("Enter your height:");
		
		int height =n.nextInt();
		
		System.out.println("Enter your gender:");
		
		String gender=n.next();
		
		System.out.println ("My name is "+name+".");
		System.out.println ("My age is "+age+".");
		System.out.println ("My height is "+height +"cm"+".");
		System.out.println ("My gender is "+gender+".");
		
    }
	

	public static void main (String[]args) 
	
	{
		
		Scanner s= new Scanner (System.in);
		
		System.out.println("Enter your age:");
		
		int age=s.nextInt();
		
		if (age>=18)
	
		{
			System.out.println("Person is Eligible for Vote");
		}
		
		else
			
		{
			System.out.println("Person is Not eligible for Vote");
		}
		
		//assign1();
	}
	
}
