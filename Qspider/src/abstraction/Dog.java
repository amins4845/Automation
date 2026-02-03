package abstraction;

public class Dog extends Animal implements Pet {

	@Override
	
	public void eat()
	{
		System.out.println("Dog is eating Pedigree");
	}

	@Override
	
	public void play ()
	{
		System.out.println("Playing with tennis ball");
	}
	
	
	

}
