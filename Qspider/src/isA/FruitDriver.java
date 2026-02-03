package isA;

public class FruitDriver {
	
	public static void main(String[] args) {
		 
		Fruit a=new Apple ("Apple","Red");
		
		System.out.println(a.name);
		System.out.println(a.color);
		
		Fruit o=new Orange ("Orange","Orange");
		
		System.out.println(o.name);
		System.out.println(o.color);
		
		Fruit m=new Mango ("Mango","Yellow");
		
		System.out.println(m.name);
		System.out.println(m.color);
	}

}
