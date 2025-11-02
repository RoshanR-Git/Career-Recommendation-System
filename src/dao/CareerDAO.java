package dao;

import util.DBConnection;
import model.Career;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CareerDAO
{
	public List<Career> getCareerByInterest(String interest)
	{
	List<Career> careers = new ArrayList<>();
	String sql = "SELECT * FROM careers WHERE interest_keyword LIKE ?";
	
	try (Connection con = DBConnection.getConnection();
		 PreparedStatement ps = con.prepareStatement(sql))
	{
		ps.setString(1, "%" + interest + "%");
		ResultSet rs = ps.executeQuery();
		
		while(rs.next())
		{
			Career c = new Career();
			c.setId(rs.getInt("id"));
			c.setName(rs.getString("name"));
			c.setDescription(rs.getString("description"));
			c.setInterestKeyword(rs.getString("interest_keyword"));
			careers.add(c);
		}
	}
	catch (SQLException e)
	{
		e.printStackTrace();
	}
	return careers;
	}
}

