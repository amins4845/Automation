package isA;

public class Text extends File {
	
	int noOfLines;
	
	Text(String ext,String name,int size,int noOfLines)
	{
		super(ext,name,size);
		this.noOfLines=noOfLines;
	}
	
	

}
