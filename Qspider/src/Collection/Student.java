package Collection;

public class Student implements Comparable<Student> {

	 int id;
	 String name;
	 int age ;
	 
	 Student (int id, String name,int age) {
		 
		 this.id=id;
		 this.name=name;
		 this.age=age;
		
	 }
	  @Override 
	  public String toString() 
	  {
		  
		 return id+" "+name+" "+age; 
	  }
	 
	  public int compareTo(Student o)
	  {
		//  Student s=(Student)o;  //Downcasting
		//  if (this.id>s.id)
		//	  return 1;
		//  else if (this.id<s.id)
		//	  return -1;
		//  else 
		//	  return 0;
		  
		  return -1*this.name.compareTo(o.name); ///String sorting by comparing --with -1 multiply it will sort in Descending order
	  }
}
