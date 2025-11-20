package filteronemployeelist.com;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Employee2 {

	
	
	int id ;
	int age;
	double salary;
	
	String name;
	String departmant;	
	
	
	
	
	
	
	
	
	public int getId() {
		return id;
	}








	public void setId(int id) {
		this.id = id;
	}








	public int getAge() {
		return age;
	}








	public void setAge(int age) {
		this.age = age;
	}








	public double getSalary() {
		return salary;
	}








	public void setSalary(double salary) {
		this.salary = salary;
	}








	public String getDepartmant() {
		return departmant;
	}








	public void setDepartmant(String departmant) {
		this.departmant = departmant;
	}













	public Employee2(int id, int age, double salary, String name, String departmant) {
		super();
		this.id = id;
		this.age = age;
		this.salary = salary;
		this.name = name;
		this.departmant = departmant;
	}








	public String getName() {
		return name;
	}








	public void setName(String name) {
		this.name = name;
	}








	@Override
	public String toString() {
		return "Employee2 [id=" + id + ", age=" + age + ", salary=" + salary + ", name=" + name + ", departmant="
				+ departmant + "]";
	}








	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		List<Employee2>  employees=Arrays.asList(
				new Employee2(1, 28, 7000, "Ram" ,"IT"),
				new Employee2(2, 21, 9000, "Dipak","ADMIN"), 
				new Employee2(3, 21, 10000, "Ram","USER"), 

				new Employee2(4, 13, 8000, "Raj","HR"),
				new  Employee2(5, 23, 3000, "Array","USER"),
				new  Employee2(6, 26, 4000, "Dipak","ADMIN")
				
			);
		
/*
Employee2 [id=1, age=28, salary=7000.0, name=Ram, departmant=IT]
Employee2 [id=2, age=21, salary=9000.0, name=Dipak, departmant=ADMIN]
Employee2 [id=3, age=21, salary=10000.0, name=Ram, departmant=USER]
Employee2 [id=4, age=35, salary=8800.0, name=Raj, departmant=]
Employee2 [id=5, age=23, salary=3000.0, name=Array, departmant=USER]
Employee2 [id=6, age=26, salary=4000.0, name=Dipak, departmant=ADMIN]
*/
		
	
	
		
		
		
		
	List<String>details=employees.stream()
			.map(e->e.getName()+" - "+e.getSalary())
			.collect(Collectors.toList());

			
		
		System.out.println(details);
		
		
		
	/*	
		
		
		
boolean  Any_IT_Depart =employees.stream()
				
		.anyMatch(e->e.getDepartmant().equals("I"));
		
		
		System.out.println(Any_IT_Depart);

		*/
		
		
		
		/*
		 * check if all Employee are above 18  years
		 * 
		 * 
		boolean  Above18years =employees.stream()
				
				.allMatch(e->e.getAge()>18);
		
		
		System.out.println(Above18years);

		
		*/
		
		
		/*
		
	//	Minimum  age of Employee 
		
	Employee2  minimumage	=employees.stream()
			.min(Comparator.comparing(Employee2::getAge))
			.get();
	
	
	System.out.println("Minimum age is "+minimumage);

		
		*/
		
		
		
	/*	   increase salary of HR Employees by 10%
		
		employees.stream()
.filter(e->e.getDepartmant().equals("HR"))
.forEach(e->e.salary=e.salary*1.10);
			
			
		
		System.out.println();
		

		employees.forEach(System.out::println);
		
		
		*/
		
		
		
	/*	
		
		Set<String>nameSet= new HashSet<>();
		
		
	List<String>  duplicatesname  =	employees.stream()
			
			
			.map(Employee2::getName)
			.filter(n -> !nameSet.add(n) )
			
			
		.collect(Collectors.toList());
		
	
	
	System.out.println(duplicatesname);
	
	*/
	/*	
		
Employee2 employeenamewise = employees.stream()
				.filter(e->e.getName().equals("Raja"))
				.findFirst()
				.orElse( null);
if(employeenamewise==null)
	
{
	System.out.println("Employee name not found ");

}

else {
		
		System.out.println("employee name is  "+employeenamewise.getName());
		
		
}		
		
		
	*/	
		
		
		
		
	/*	
double  AvgSalary=employees.stream()
				
				.filter(e->e.getDepartmant().equals("ADMIN"))
				
				.mapToDouble(Employee2::getSalary)
				
				.average()
				.getAsDouble();
		System.out.println("Admin Average Salary "+AvgSalary);

		*/
		
		
		/*  Admin total Salary  
		
		double  AdmintotalSalary=employees.stream()
				
				.filter(e->e.getDepartmant().equalsIgnoreCase("Admin"))
				
				.mapToDouble(Employee2::getSalary)
				.sum();
		System.out.println("Admin total Salary "+AdmintotalSalary);

		
		*/
		
		
	/*  Total Salary of   ALL Employees Salary	
		double  totalSalary=employees.stream()
				.mapToDouble(Employee2::getSalary)
				.sum();
		
		System.out.println("Total Salary of   ALL Employees Salary"+totalSalary);
		
		*/
		
		/*  "Total count   of   Departmant  number  wise
		
	Map<String, Long> depcount	=employees.stream()
		
			
			.collect(Collectors.groupingBy(Employee2::getDepartmant,Collectors.counting()));
	
	
	System.out.println("Total count   of   Departmant  number  wise "+depcount);
		
		
		*/
		
		
	/*	
		
	Map<String, List<Employee2>>   groupbydepat    =	employees.stream()
			
			.collect(Collectors.groupingBy(Employee2::getDepartmant));
			


		
		System.out.print(groupbydepat);
		*/
		
		
	/*	Employee second highest Salary
		Employee2 secondhighestsal= employees.stream()
				.sorted(Comparator.comparing(Employee2::getSalary).reversed())
				.skip(1)
				.findFirst()
.get();
		
		
		System.out.println("Employee second highest Salary"+secondhighestsal);
		
		*/
		
	/*	
		
	Employee2 highestsal= employees.stream()
			.max(Comparator.comparing(Employee2::getSalary))
			
			.get();
    System.out.println(highestsal);
    
    
    */

		
		
		
	/*	sorting by desendingsalar
		
		
		List<Employee2>  desendingsalary=employees.stream()
				
				
				.sorted(Comparator.comparing(Employee2::getSalary).reversed())
				.collect(Collectors.toList())	;

        System.out.println(desendingsalary);

	*/	
		
		
		
		
	/*	
		List<Employee2> sorted = employees.stream()
				.sorted(Comparator.comparing(Employee2::getSalary))
				.collect(Collectors.toList())	;

               System.out.println(sorted);
		
		
		

		*/
		
		
		
		
		/*
		 * 
		 * get  Employees with Salary
		List<Employee2> stream = employees.stream()
				.filter(e->e.getSalary()>5000)
.collect(Collectors.toList())	;
		
		
		
		System.out.println(stream);

*/


		/*
		 * 
		 *  Display Employee name
		employees.stream()
		.map(     Employee2::getName)
		
		.forEach(System.out::println);
		
		
		*/
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
