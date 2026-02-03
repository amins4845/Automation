package CollectionTreeSet;

import java.util.Objects;

public class Employee implements Comparable {
	
	String name;
	int id;
	String designation;
	
	
	public Employee(String name, int id, String designation) {
		super();
		this.name = name;
		this.id = id;
		this.designation = designation;
	}


	@Override
	public String toString() {
		return "Employee [name=" + name + ", id=" + id + ", designation=" + designation + "]";
		
		
	}
	
	
	@Override
	public boolean equals(Object o) {
		Employee e = (Employee) o;
		return Objects.equals(designation, e.designation) && id == e.id && Objects.equals(name, e.name);
	}


	@Override
	public int hashCode() {
		return Objects.hash(designation, id, name);
	}
	
	@Override
	
	public int compareTo(Object o)
	{
		Employee e=(Employee)o ;
				if (this.id>e.id)
					return 1;
				else if (this.id<e.id)
					return -1;
				else 
					return 0;
				
				
	}
}
