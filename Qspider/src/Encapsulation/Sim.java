package Encapsulation;

public class Sim {
	
	private long number;
	private String serviceprovider;
	private double plan;
	
	public long getnumber() 
	{
		return number;
		
	}
		public String getserviceprovider()
		{
			return serviceprovider ;
		}
     
		public void setserviceprovider(String serviceprovider) 
		{
		 
			this.serviceprovider=serviceprovider;
		}
			
		public double getplan() 
		{
			return plan;
		}
				
		public void setplan(double plan) 
		{
			this.plan=plan;
		}
			
		Sim (long number,String serviceprovider,double plan)
			
		{
			this.number=number;
			this.serviceprovider=serviceprovider;
			this.plan=plan;
				
			}
}
