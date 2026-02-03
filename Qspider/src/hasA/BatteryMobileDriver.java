package hasA;

public class BatteryMobileDriver {
	
	public static void main(String[] args) {
		
		NewMobile m=new NewMobile("Vivo","White",3,new Battery(1,3000));
		
		System.out.println(m.brand);
		System.out.println(m.color);
		System.out.println(m.ram);
		System.out.println(m.b.batteryno);
		System.out.println(m.b.price);
	}

}
