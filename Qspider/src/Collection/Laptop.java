package Collection;

public class Laptop {
	
	String brand;
	int price;
	String color;
	
	Laptop (String brand,int price,String color)
	{
		this.brand=brand;
		this.price=price;
		this.color=color;
				
	}
      
	@Override 
	
	public String toString() 
	{
		return brand+" "+price+" "+color ;
	}
}
