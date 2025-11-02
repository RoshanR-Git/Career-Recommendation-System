package util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection
{
	private static final String url = "jdbc:mysql://localhost:3306/career_recommendation";
	private static final String username = "root";
	private static final String password = "SQLprojects69";
	
	public static Connection getConnection()
	{
		Connection conn = null;
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection(url,username,password);
		}
		catch (ClassNotFoundException e)
		{
			System.out.println("JDBC Driver not found.");
		}
		catch (SQLException e)
		{
			System.out.println("Can't connect to the Database.");
		}
		return conn;
	}
}