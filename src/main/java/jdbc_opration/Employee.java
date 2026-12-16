package jdbc_opration;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor


public class Employee extends Person {
	private int emp_id;
	private double salary;
	private String dept;

	public Employee(int emp_id, String name, int age, String city, double salary, String dept) {
		super(name, age, city);
		this.emp_id = emp_id;
		this.salary = salary;
		this.dept = dept;
	}

	public void displayDetails() {
		System.out.println("ID: " + emp_id + " | Name: " + getName() + " | Age: " + getAge()
				+ " | City: " + getCity() + " | Salary: " + salary + " | Dept: " + dept);
	}
}
