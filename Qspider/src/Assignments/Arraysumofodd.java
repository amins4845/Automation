package Assignments;


import java.util.Scanner;

public class Arraysumofodd {
	
	public static void main(String[] args) 
	{
		
		Scanner s=new Scanner(System.in);
		
		int a[]=new int[5];
		int sum=0 ;
		
		System.out.println("Enter the numbers:");
		
		for (int i=0;i<=a.length-1;i++) 
			
		{
			a[i]=s.nextInt();
		}
	
		for (int j=0;j<=a.length-1;j++)
		{
		    if (a[j] %2!=0) 
			{
				sum +=a[j];
				
			}
				
		}
		    System.out.println("The sum of odd numbers in this array is:"+sum);
	}
}
