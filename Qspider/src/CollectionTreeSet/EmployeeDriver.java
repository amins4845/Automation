package CollectionTreeSet;

import java.util.TreeSet;

public class EmployeeDriver {
	
	public static void main(String[] args) {
		
		TreeSet t = new TreeSet ();
		t.add(new Employee ("Akash",1,"Dev"));
		t.add(new Employee ("Mukesh",10,"Tester"));
		t.add(new Employee ("Sweekar",3,"Analyst"));
		
		System.out.println(t);
		
		TreeSet t1 = new TreeSet (new SortByNameDesc());
		t1.add(new Employee ("Akash",1,"Dev"));
		t1.add(new Employee ("Mukesh",10,"Tester"));
		t1.add(new Employee ("Sweekar",3,"Analyst"));
		
		System.out.println(t1);
	}

}
