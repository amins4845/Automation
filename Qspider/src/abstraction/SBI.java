package abstraction;

public class SBI implements Bank{
	
	@Override 
	public void deposit()
	{
		System.out.println("Amount deposited");
	}
     
    @Override
    public void withdrawn()
    {
    	System.out.println("Amount Withdrawn");
    }
}
