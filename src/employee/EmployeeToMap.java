package employee;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeToMap {

	public static void main(String[] args) {
		
		List<Employee> empList=new ArrayList();
		
		empList.add(new Employee(0, "ram", 2000, "Hr"));
		empList.add(new Employee(1, "sam", 1000, "admin"));
		empList.add(new Employee(2, "ram", 9000, "IT"));
		empList.add(new Employee(3, "teja", 6000, "Non IT"));
		empList.add(new Employee(3, "teja", 6000, "Non IT"));
		empList.add(new Employee(3, "teja", 6000, "Non IT",Arrays.asList(new Projects("10", "ibm product", "IBM"))));

		
		Map<Integer,String> map = empList.stream().filter(e->e.getName().equals("ram") && e.getSalary()>6000).
			collect(Collectors.toMap(e->e.getId(),e->e.getName()));
		
		//System.out.println(map);
		
		//List<String> flatmap = empList.stream().flatMap(emp->emp.getProjects().stream()).
			//	map(p->p.getName()).collect(Collectors.toList());
		//System.out.println(flatmap);
		 	
		List<Employee> salaryList = empList.stream().sorted(Collections.reverseOrder(Comparator.comparing(Employee::getSalary)))
			.collect(Collectors.toList());
		System.out.println(salaryList);
		
		System.out.println(empList.stream().max(Comparator.comparing(Employee::getSalary)).get());

	}

}