package Object;

public class Student {

	String name;
	int Id;
	int age;
	
	Student (String name)
	{
		this.name=name;

	}
	
	Student (String name,int id)
	{
		this (name);
		this.Id=id;
	}
	Student (String name,int id,int age){
		
		this(name,id);
		this.age=age;
	}
}
