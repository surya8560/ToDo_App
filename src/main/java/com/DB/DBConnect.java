package com.DB;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect{
	
	private static Connection connect;
	
	public static Connection getConnect()
	{
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			connect=DriverManager.getConnection("jdbc:mysql://localhost:3307/todo","root","root");
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return connect;
	}

}
