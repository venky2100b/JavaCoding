package employee;

import java.util.List;
import java.util.Objects;

public class Employee {
	int id;
	String name;
	int Salary;
	String dept;
	List<Projects> projects; 
	public int getId() {
		return id;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", Salary=" + Salary + ", dept=" + dept + "]";
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Employee(int id, String name, int salary, String dept) {
		this.id = id;
		this.name = name;
		Salary = salary;
		this.dept = dept;
	}
	public Employee(int id, String name, int salary, String dept, List<Projects> projects) {
		super();
		this.id = id;
		this.name = name;
		Salary = salary;
		this.dept = dept;
		this.projects = projects;
	}
	public List<Projects> getProjects() {
		return projects;
	}
	public void setProjects(List<Projects> projects) {
		this.projects = projects;
	}
	public int getSalary() {
		return Salary;
	}
	public void setSalary(int salary) {
		Salary = salary;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return id == other.id && Objects.equals(name, other.name);
	}
}
