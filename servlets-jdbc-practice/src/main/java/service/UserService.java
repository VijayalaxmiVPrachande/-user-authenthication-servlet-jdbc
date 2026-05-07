package service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

import entity.User;
import jakarta.servlet.ServletContext;

public class UserService {
	
	static int count = 2;
	
	public void createUser(User u, ServletContext context) throws ClassNotFoundException, SQLException {
		
		//get data from context
		String name = context.getInitParameter("dbUsername");
		String password = context.getInitParameter("dbPassword");
		String url = context.getInitParameter("url");
		String driver = context.getInitParameter("driver");
		
		System.out.println(name);
		System.out.println(password);
		System.out.println(url);
		System.out.println(driver);
		
		//store in db
		Class.forName(driver);
		
		Connection con = DriverManager.getConnection(url, name, password);
		
		PreparedStatement ps = con.prepareStatement("Insert into users values (?,?,?,?)");
		ps.setInt(1, count++);
		ps.setString(2, u.getUsername());
		ps.setString(3, u.getEmail());
		ps.setString(4, u.getPassword());
		
		//save
		int insertCount = ps.executeUpdate();
		
		if(insertCount == 1) {
			System.out.println("inserted successfully");
		} else {
			System.out.println("failed to register");
		}
		
		con.close();
		
		
		
	}
	public boolean validateUser(String email, String password, ServletContext context)
	        throws Exception {

	    String name = context.getInitParameter("dbUsername");
	    String dbPassword = context.getInitParameter("dbPassword");
	    String url = context.getInitParameter("url");
	    String driver = context.getInitParameter("driver");

	    Class.forName(driver);
	    Connection con = DriverManager.getConnection(url, name, dbPassword);

	    PreparedStatement ps = con.prepareStatement(
	        "SELECT * FROM users WHERE email=? AND password=?"
	    );

	    ps.setString(1, email);
	    ps.setString(2, password);

	    ResultSet rs = ps.executeQuery();

	    boolean exists = rs.next();

	    con.close();

	    return exists;
	}
	public User getUser(String email, String password, ServletContext context)
	        throws Exception {

	    String name = context.getInitParameter("dbUsername");
	    String dbPassword = context.getInitParameter("dbPassword");
	    String url = context.getInitParameter("url");
	    String driver = context.getInitParameter("driver");

	    Class.forName(driver);
	    Connection con = DriverManager.getConnection(url, name, dbPassword);

	    PreparedStatement ps = con.prepareStatement(
	        "SELECT * FROM users WHERE email=? AND password=?"
	    );

	    ps.setString(1, email);
	    ps.setString(2, password);

	    ResultSet rs = ps.executeQuery();

	    if (rs.next()) {
	        User u = new User();
	        u.setId(rs.getInt(1));
	        u.setUsername(rs.getString(2));
	        u.setEmail(rs.getString(3));
	        u.setPassword(rs.getString(4));

	        return u;
	    }

	    return null;
	}

}
