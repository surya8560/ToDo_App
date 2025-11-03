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

@WebServlet("/delete")
public class DeleteServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id = Integer.parseInt(req.getParameter("id"));
		ToDoDAO dao = new ToDoDAO(DBConnect.getConnect());
		boolean b = dao.deleteToDo(id);
		HttpSession session = req.getSession();
		if(b)
		{
			session.setAttribute("smsg", "ToDo Deleted Successfully !");
			resp.sendRedirect("index.jsp");
		}
		else {
			session.setAttribute("fmsg", "Something Wrong !");
			resp.sendRedirect("index.jsp");
		}
	}
}
