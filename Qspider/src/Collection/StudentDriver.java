package Collection;

import java.util.ArrayList;
import java.util.Collections;

public class StudentDriver {
 
	 public static void main (String[]args) {
		 
		 Student s= new Student (10,"Akash",21);
		 Student s1=new Student (11,"Rajat",25);
		 
		 ArrayList <Student> al= new ArrayList ();
		  al.add(s);
		  al.add(s1);
		  
		 al.add(new Student (3,"Mukesh",26));
		  Collections.sort(al);
		  System.out.println(al);
		  
		 
		 
		 
		 
	 }
	

}
