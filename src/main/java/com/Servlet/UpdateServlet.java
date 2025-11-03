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
import com.Entity.ToDoDetails;
@WebServlet("/update_todo")
public class UpdateServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id =Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		String todo=req.getParameter("todo");
		String status = req.getParameter("status");
		
		ToDoDAO dao = new ToDoDAO(DBConnect.getConnect());
		ToDoDetails t=new ToDoDetails();
		t.setId(id);
		t.setName(name);
		t.setTodo(todo);
		t.setStatus(status);
		boolean b =dao.updateToDo(t);
		HttpSession session = req.getSession();
		if(b)
		{
			session.setAttribute("smsg", "ToDo Updated Successfully !");
			resp.sendRedirect("index.jsp");
		}
		else {
			session.setAttribute("fmsg", "Something Wrong !");
			resp.sendRedirect("index.jsp");
		}
	}
}
