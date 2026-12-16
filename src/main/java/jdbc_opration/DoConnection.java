package jdbc_opration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DoConnection{
private static String className="com.mysql.cj.jdbc.Driver";
	private static String databaseurl="jdbc:mySQL://localhost:3306/";
	private static String databaseName="company";
	private static String userName= "root";
	private static String userPassword= "Yash@8055";
	private static Connection connection = null;
	private static Statement statement=null;
	private static ResultSet resultSet=null;
	private static PreparedStatement preparedStatement=null;
	
	// 1. Insert Employee
	public void insertEmployee(Employee emp) {
		String query = "insert into employee_crud values(?,?,?,?,?,?)";
		try {
			OpenConnection();
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setInt(1, emp.getEmp_id());
			preparedStatement.setString(2, emp.getName());
			preparedStatement.setInt(3, emp.getAge());
			preparedStatement.setString(4, emp.getCity());
			preparedStatement.setDouble(5, emp.getSalary());
			preparedStatement.setString(6, emp.getDept());
			int row = preparedStatement.executeUpdate();
			if (row > 0)
				System.out.println("Employee Inserted Successfully!");
			else
				System.out.println("Insert Failed!");
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
	}

	// 2. Update Employee Salary
	public void updateEmployeeSalary(int emp_id, double newSalary) {
		String query = "update employee_crud set salary = ? where emp_id = ?";
		try {
			OpenConnection();
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setDouble(1, newSalary);
			preparedStatement.setInt(2, emp_id);
			int row = preparedStatement.executeUpdate();
			if (row > 0)
				System.out.println("Employee Salary Updated!");
			else
				System.out.println("Employee ID Not Found!");
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
	}

	// 3. Delete Employee
	public void deleteEmployee(int emp_id) {
		String query = "delete from employee_crud where emp_id = ?";
		try {
			OpenConnection();
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setInt(1, emp_id);
			int row = preparedStatement.executeUpdate();
			if (row > 0)
				System.out.println("Employee Deleted Successfully!");
			else
				System.out.println("Employee ID Not Found!");
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
	}

	public void showAllEmployees() {
		String query = "select * from employee_crud";
		try {
			OpenConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(query);
			while (resultSet.next()) {
				Employee emp = new Employee(
					resultSet.getInt("emp_id"),
					resultSet.getString("name"),
					resultSet.getInt("age"),
					resultSet.getString("city"),
					resultSet.getDouble("salary"),
					resultSet.getString("dept")
				);
				emp.displayDetails();
			}
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
	}
	
	public void updateDepartmentData(int d_id, String new_d_name) {
		String query = "update department set d_name = ? where d_id = ?";
		try {
			OpenConnection();
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setString(1, new_d_name);
			preparedStatement.setInt(2, d_id);
			int row = preparedStatement.executeUpdate();
			if (row > 0)
				System.out.println("Department Data Updated...");
			else
				System.out.println("Department ID Not Found...");
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
	}

	// 2. Department Record Delete karnyasathi (d_id nusar)
	public void deleteDepartmentData(int d_id) {
		String query = "delete from department where d_id = ?";
		try {
			OpenConnection();
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setInt(1, d_id);
			int row = preparedStatement.executeUpdate();
			if (row > 0)
				System.out.println("Department Data Deleted...");
			else
				System.out.println("Department ID Not Found...");
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
	}
	
	public void insertDepartmentData(Department department) {
		String query="insert into department values(?,?)";
		try {
			OpenConnection();
			preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, department.getD_id());
			preparedStatement.setString(2, department.getD_name());
			int row=preparedStatement.executeUpdate();
			if(row>0)
				System.out.println("Department Data Inserted...");
			else 
				System.out.println("Department Data Not Inserted...");
		}catch(SQLException e) {
			System.out.println(e);
		}finally {
			closeConnection();
			}
		}
	public void showDepartmentById(int departmentd_id) {
		String query="select * from department where d_id=?";
		try {
			OpenConnection();
			preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, departmentd_id);
			resultSet=preparedStatement.executeQuery();
			while(resultSet.next()) {
				System.out.println("ID--"+resultSet.getInt(1));
				System.out.println("Name--"+resultSet.getString(2));
			}
		}catch(SQLException e)	{
				System.out.println(e);
			}finally {
				closeConnection();
			}
	   }
	private void OpenConnection() {
		try {
			Class.forName(className);
			connection=DriverManager.getConnection(databaseurl+databaseName,userName,userPassword);
			connection.createStatement();
		}catch(ClassNotFoundException e) {
			System.out.println(e);
		}catch(SQLException e) {
			System.out.println(e);
		}
	}
	
	public void getAllConnection() {
		String query="select*from department";
		try {
			OpenConnection();
			statement=connection.createStatement();
			resultSet=statement.executeQuery(query);
			while(resultSet.next()){
				System.out.println("-----------");
				System.out.println("ID--"+resultSet.getInt(1));
				System.out.println("Name--"+resultSet.getString(2));
//				System.out.println("Age--"+resultSet.getInt(3));
//				System.out.println("CITY--"+resultSet.getInt(4));
			}
			
		}catch(SQLException e) {
			System.out.println(e);
		}finally {
			closeConnection();
		}
		
	}
	private void closeConnection() {
		try {
			if(statement!=null)
				statement.close();
			if(connection!=null)
				connection.close();
		}catch(NullPointerException e){
			System.out.println(e);
		}catch(SQLException e) {
			System.out.println(e);
		}
	}}