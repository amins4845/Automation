package isA;

public class ShapeDriver {
	public static void main(String[] args) {
		
		Circle c=new Circle("Circle",22.50,3.5);
		
		System.out.println(c.name);
		System.out.println(c.area+" m/sq");
		System.out.println(c.radius+" CM");
		
		Rectangle r=new Rectangle("Rectangle",16.00,4,4);
		
		System.out.println(r.name);
		System.out.println(r.area+" m/Sq");
		System.out.println(r.length+" CM");
		System.out.println(r.breadth+" CM");
		
		Square s=new Square ("Square",16.00,4);

		System.out.println(s.name);
		System.out.println(s.area+" m/Sq");
		System.out.println(s.side);
	}

}
