package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.Entity.*;
import java.util.*;

public class ToDoDAO {
	private Connection conn;

	public ToDoDAO(Connection conn) {
		this.conn = conn;
	}
	
	public boolean addToDo(String name , String todo , String status)
	{
		boolean check=false;
		try 
		{
			String sql="insert into todo_app(name,todo,status) values(?,?,?)";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, name);
			ps.setString(2, todo);
			ps.setString(3, status);
			
			int i = ps.executeUpdate();
			if(i==1)
				check=true;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return check;
	}
	
	public List<ToDoDetails> getToDo()
	{
		List<ToDoDetails> list = new ArrayList<ToDoDetails>();
		ToDoDetails t = null;
		
		try {
			String sql = "select * from todo_app";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while(rs.next())
			{
				t=new ToDoDetails();
				t.setId(rs.getInt(1));
				t.setName(rs.getString(2));
				t.setTodo(rs.getString(3));
				t.setStatus(rs.getString(4));
				
				list.add(t);
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return list;
	}
	public ToDoDetails getToDoById(int id)
	{
		ToDoDetails t = null;
		
		try {
			String sql="select * from todo_app where id=?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			while(rs.next())
			{
				t=new ToDoDetails();
				t.setId(rs.getInt(1));
				t.setName(rs.getString(2));
				t.setTodo(rs.getString(3));
				t.setStatus(rs.getString(4));
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		return t;
	}
	public boolean updateToDo(ToDoDetails t)
	{
		boolean check=false;
		
		try {
			String sql="update todo_app set name=?,todo=?,status=? where id=? ";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, t.getName());
			ps.setString(2, t.getTodo());
			ps.setString(3, t.getStatus());
			ps.setInt(4, t.getId());
			
			int i =ps.executeUpdate();
			if(i==1)
				check=true;
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return check;
	}
	public boolean deleteToDo(int id)
	{
		boolean check=false;
		
		try {
			String sql ="delete from todo_app where id=?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, id);
			
			int i = ps.executeUpdate();
			if(i==1)
				check=true;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return check;
	}
}
