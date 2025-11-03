<%@page import="com.Entity.ToDoDetails"%>
<%@page import="com.DB.DBConnect"%>
<%@page import="com.DAO.ToDoDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ToDo-Application</title>
<link rel="stylesheet" href="Styles/add.css">
</head>
<body>
	<%@ include file="component/nav.jsp" %>
	<div class="outer">
		<div class="inner">
			<h3>Update Your ToDo Here</h3>
			
			<%
				int id =Integer.parseInt(request.getParameter("id"));
				ToDoDAO dao = new ToDoDAO(DBConnect.getConnect());
				ToDoDetails t =dao.getToDoById(id);
			%>
			
			<form action="update_todo" method="post">
			<input type="hidden" value="<%=t.getId()%>" name="id">
			<label for="name">Name</label>
			<input type="text" placeholder="enter your Name" id="name" name="name" value="<%=t.getName()%>">
			<label for="todo">ToDo</label>
			<input type="text" placeholder="enter your Task" id="todo" name="todo" value="<%=t.getTodo()%>">
			<label for="sts">Status</label>
			<select name="status">
				<%
				if("pending".equals(t.getStatus()))
				{
				%>
				<option value="pending">Pending</option>
				<option value="complete">Complete</option>
				<%}
				else{
				%>
				<option value="complete">Complete</option>
				<option value="pending">Pending</option>
				<%} %>
			</select>
			<div class="btn">
				<input type="submit" value="Update ToDo">
			</div>
			</form>
		</div>
	</div>
</body>
</html>