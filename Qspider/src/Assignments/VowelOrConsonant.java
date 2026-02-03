package Assignments;

import java.util.Scanner;
public class VowelOrConsonant {
	
	public static void main (String[]args)
	{
		Scanner s= new Scanner (System.in);
		System.out.println ("Enter the alphabate");
		
		char a=s.next().charAt(0);
		
		if (a=='a' || a=='e' || a=='i' ||a=='o' || a=='u' || a=='A'||a=='E'||a=='I'||a=='O'||a=='U')
		{
			
		System.out.println("Entered alphabate is vowel");
		
		}
		else
		{
			System.out.println("Entered alphabate is Consonant");
		}
	}

}
