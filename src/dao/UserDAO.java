package dao;

import util.DBConnection;
import model.User;
import java.sql.*;

public class UserDAO
{
	public void addUser(User user)
	{
		String sql = "INSERT INTO users (name,age,interest) VALUES (?,?,?)";
		
		try(Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql))
		{
			ps.setString(1, user.getName());
			ps.setInt(2, user.getAge());
			ps.setString(3, user.getInterest());
			
			ps.executeUpdate();
			System.out.println("User Added Successfully.");
		}
		catch (SQLException e)
		{
			System.out.println("Error Handling User.");
			e.printStackTrace();
		}
	}
	
	public User getLastInsertedUser()
	{
		String sql = "SELECT * FROM users ORDER BY id DESC LIMIT 1";
		User user = null;
		
		try(Connection con = DBConnection.getConnection();
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(sql))
		{
			if(rs.next())
			{
				user = new User();
				user.setId(rs.getInt("id"));
				user.setName(rs.getString("name"));
				user.setAge(rs.getInt("age"));
				user.setInterest(rs.getString("interest"));
			}
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
		return user;
	}
	
}