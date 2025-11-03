package com.Servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.DAO.ToDoDAO;
import com.DB.DBConnect;
@WebServlet("/add_todo")
public class AddServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("name");
		String todo=req.getParameter("todo");
		String status=req.getParameter("status");
		
		ToDoDAO dao = new ToDoDAO(DBConnect.getConnect());
		boolean b = dao.addToDo(name, todo, status);
		
		HttpSession session = req.getSession();
		if(b)
		{
			session.setAttribute("smsg", "ToDo Addedd Successfully !");
			resp.sendRedirect("index.jsp");
		}
		else {
			session.setAttribute("fmsg", "Something Wrong !");
			resp.sendRedirect("index.jsp");
		}
		
	}
}
