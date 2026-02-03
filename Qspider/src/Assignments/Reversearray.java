package Assignments;

import java.util.Scanner ;

public class Reversearray {

	public static void main(String[] args) {
		
		int [] a=new int[3];
		Scanner s=new Scanner (System.in);
		
		System.out.println("Enter the values");
	

	    for (int i=0;i<a.length;i++)
	    {
	    	a[i]=s.nextInt();
	    }
	    
	    System.out.println("The reverse order is :");
	    
	   for (int i=a.length-1;i>=0;i--)
		   
	   {
		   System.out.println(a[i]);
	   }
	}
	
}
