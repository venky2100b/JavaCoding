package streams;

 import java.util.*;
 import java.util.stream.Collectors;

import pojo.Employee;

public class EmpployeTest {
public static void main(String[] args) {
	
	List<Employee> empList=new ArrayList();
	empList.add(new Employee(0, "ram", 2000, "Hr"));
	empList.add(new Employee(1, "sam", 1000, "admin"));
	empList.add(new Employee(2, "honey", 9000, "IT"));
	empList.add(new Employee(3, "teja", 6000, "Non IT"));
	empList.add(new Employee(3, "teja", 6000, "Non IT"));

	
	// sort the employees based on there salary
	//List<Employee> list = empList.stream().sorted((e1,e2)-> e2.getSalary()-e1.getSalary()).collect(Collectors.toList());
	System.out.println(empList.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).collect(Collectors.toList()));
	System.err.println(empList.stream().sorted(Comparator.comparing(Employee::getSalary)).collect(Collectors.toList()));

	// fetch top3 salaries

	//List<Employee> list = empList.stream().sorted((e1,e2)-> e2.getSalary()-e1.getSalary()).limit(3).collect(Collectors.toList());
	
	// salaries less than 3rd highest salary
	
	List<Employee> list = empList.stream().sorted((e1,e2)-> e2.getSalary()-e1.getSalary()).skip(3).collect(Collectors.toList());

	List<Integer> list2 = empList.stream().map(s->s.getSalary()).collect(Collectors.toList());
			IntSummaryStatistics summary= list2.stream().mapToInt(s->s).summaryStatistics();
	System.out.println(summary);
	
	// group orders by id and calculate the total salary amount per user using streams
	Map<Integer,Integer> sum = empList.stream().collect(Collectors.groupingBy(Employee::getId,Collectors.summingInt(Employee::getSalary)));
	System.out.println(sum);

	
	

}
}
