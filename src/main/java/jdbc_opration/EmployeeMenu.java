package jdbc_opration;

import java.util.Scanner;
public class EmployeeMenu {
	private Scanner sc = new Scanner(System.in);
	private DoConnection dc = new DoConnection();

	public void startMenu() {
		int choice;
		do {
			System.out.println("\n--- Employee CRUD Menu ---");
			System.out.println("1. Insert Employee");
			System.out.println("2. Update Employee Salary");
			System.out.println("3. Delete Employee");
			System.out.println("4. Show All Employees");
			System.out.println("5. Exit");
			System.out.print("Enter your choice: ");
			choice = sc.nextInt();

			switch (choice) {
			case 1:
				addEmployee();
				break;
			case 2:
				updateEmployee();
				break;
			case 3:
				removeEmployee();
				break;
			case 4:
				dc.showAllEmployees();
				break;
			case 5:
				System.out.println("Exiting...");
				break;
			default:
				System.out.println("Invalid Choice!");
			}
		} while (choice != 5);
		sc.close();
	}

	private void addEmployee() {
		System.out.print("Enter ID: ");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Name: ");
		String name = sc.nextLine();
		System.out.print("Enter Age: ");
		int age = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter City: ");
		String city = sc.nextLine();
		System.out.print("Enter Salary: ");
		double salary = sc.nextDouble();
		sc.nextLine();
		System.out.print("Enter Dept: ");
		String dept = sc.nextLine();

		Employee emp = new Employee(id, name, age, city, salary, dept);
		dc.insertEmployee(emp);
	}

	private void updateEmployee() {
		System.out.print("Enter Employee ID to update: ");
		int uid = sc.nextInt();
		System.out.print("Enter New Salary: ");
		double newSal = sc.nextDouble();
		dc.updateEmployeeSalary(uid, newSal);
	}

	private void removeEmployee() {
		System.out.print("Enter Employee ID to delete: ");
		int did = sc.nextInt();
		dc.deleteEmployee(did);
	}
}
