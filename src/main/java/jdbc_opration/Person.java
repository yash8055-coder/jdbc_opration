package jdbc_opration;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Person {
	private String name;
	private int age;
	private String city;
	
	public void displayDetails() {
		System.out.println("Name: "+name + ", Age: "+age + ", City: "+city);
	}
}
