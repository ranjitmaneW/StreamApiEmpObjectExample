package filteronemployeelist.com;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Employee {
	
	 private String name;
	    private double salary;
	    
	    
	    
	    
	    
		public Employee(String name, double salary) {
			super();
			this.name = name;
			this.salary = salary;
		}
		public Employee() {
			super();
			// TODO Auto-generated constructor stub
		}
		public String getName() {
			return name;
			
			
		}
		public void setName(String name) {
			this.name = name;
		}
		public double getSalary() {
			return salary;
		}
		public void setSalary(double salary) {
			this.salary = salary;
		}
		@Override
		public String toString() {
			return "Employee [name=" + name + ", salary=" + salary + "]";
		}	 
	
	    
	    
}




public class filteronemployeelist {
	public static void main(String[] args) {
		
		
		 List<Employee> employees = Arrays.asList(
		            new Employee("John", 45000),
		            new Employee("Alice", 60000),
		            new Employee("Bob", 52000),
		            new Employee("Diana", 48000)
		        );
		
	
	

    List<Employee> filteredEmployees = employees.stream()
        .filter(emp -> emp.getSalary() > 50000)
        .collect(Collectors.toList());

    filteredEmployees.forEach(System.out::println);
}
	
	

}
