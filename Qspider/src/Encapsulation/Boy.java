package Encapsulation;

public class Boy {
	
	private String name;
	private String gname;
	
	public String getname()      //getter method
	
	{
		return name;
	}
       public String getgname()  //getter method
       
       {
    	   
    	   return gname;
       }
       
         public void setgname(String gname)
         {
        	 this.gname=gname;
         }
         
         Boy(String name,String gname)
         {
        	 this.name=name;
        	 this.gname=gname;
        			 
         }
}
