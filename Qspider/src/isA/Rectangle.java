package isA;

public class Rectangle extends Shape {
	
	int length;
	int breadth;
	
	Rectangle (String name,double area,int length,int breadth)
	{
		super (name,area);
		this.length=length;
		this.breadth=breadth;
	}

}
