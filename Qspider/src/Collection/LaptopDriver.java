package Collection;

import java.util.ArrayList;
import java.util.Collections;

public class LaptopDriver {
	
	public static void main(String[] args) {
		 
		ArrayList al=new ArrayList();
		
		al.add(new Laptop ("dell",45000,"Silver"));
		al.add(new Laptop ("lenovo",60000,"Black"));
		al.add(new Laptop ("Asus",29000,"Red"));
		
		SortByBrandAsc s=new SortByBrandAsc();
		
		Collections.sort(al,s);
		
		System.out.println(al);
		
//		SortByPriceDesc s1=new SortByPriceDesc ();
		
        Collections.sort(al,new SortByPriceDesc()) ;
		
		System.out.println(al);
		
		
				
	}

}
