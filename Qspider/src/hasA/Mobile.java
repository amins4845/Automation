package hasA;

public class Mobile {
	
	String brand;
	double price;
	String Colour;
	Earphone e;
	
	Mobile (String brand,double price,String Colour)
	{
		this.brand=brand;
		this.price=price;
		this.Colour=Colour;
		
	}
     
	public void insert(Earphone e) //Creating a method to call dependant object
	
	{
		if (this.e==null) 
		{
			
			this.e=e;           //This step will insert the Earphone
			
			System.out.println("Earphone is Inserted");
			
		}
		else {
			
			System.out.println("Earphone is Already Inserted");
		}
	} 
	
	     public void remove()  //
	     {
	    	 
	    	 if (this.e!=null)
	    	 {
	    		 this.e=null;	//This step will remove the Earphone
	    		 
	    		 System.out.println("Earphone is removed");
	    	 }
	    	 
	    	 else {
	    		 
	  
	    		 System.out.println("No Earphone to be removed");
	    	 }
	     }
}
