package jdbc_opration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


 class DatabaseConnection {
	public static void main(String Desar[]) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println( "Step 1: Load the Driver Class");
			Connection connection=
			DriverManager.getConnection("jdbc:mySQL://localhost:3306/company", "root", "Yash@8055");
			System.out.println("Step 2: Establish the Conncetion");
			String query="select*from department";
			System.out.println("Step 3: Create the required statement");
			Statement statement=connection.createStatement();
			System.out.println(" Prepare the Required SQL statement");
			ResultSet resultSet=statement.executeQuery(query);
			System.out.println("Submit the SQL statement to Database");
			while(resultSet.next()){
				System.out.println("-----------");
				System.out.println("Department ID--"+resultSet.getInt(1));
				System.out.println("Department Name--"+resultSet.getString(2));
			}
			System.out.println("step 6:  Process the Results");
			statement.close();
			connection.close();
			System.out.println("Step 7: Release the Resources\r\n");
		}catch (ClassNotFoundException e) {
			System.out.println(e);
		}catch(SQLException e) {
			System.out.println(e);
		}
	}
} 
