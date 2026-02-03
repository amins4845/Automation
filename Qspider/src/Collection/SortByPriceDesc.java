package Collection;

import java.util.Comparator;

public class SortByPriceDesc implements Comparator<Laptop> {
	
	@Override 
	
	public int compare (Laptop l1, Laptop l2)
	{
		if (l1.price>l2.price)
			return -1;
		else if (l1.price<l2.price)
			return +1;
		else
			return 0;
		
	}
	
	

}
