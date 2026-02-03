package isA;

public class FileDriver {
	
	public static void main(String[] args) {
		
		Text t=new Text (".java","My program",30,200);
			
		System.out.println(t.ext);
		System.out.println(t.name);
		System.out.println(t.size);
		System.out.println(t.noOfLines);
		
	}

}
