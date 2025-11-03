<%@page import="com.Entity.ToDoDetails"%>
<%@page import="java.util.List"%>
<%@page import="com.DAO.ToDoDAO"%>
<%@page import="com.DB.DBConnect"%>
<%@page import="java.sql.Connection"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ToDo-Application</title>
<link rel="stylesheet" href="Styles/index.css">
</head>
<body>
	<%@ include file="component/nav.jsp" %>	
	<h1>ToDo-APP</h1>
	
	<%
	String smsg=(String)session.getAttribute("smsg");
	if(smsg!=null){
	%>
		<div class="sts_s"><p><%=smsg%></p></div>
	<% 
	}
	session.removeAttribute("smsg");
	%>

	<%
	String fmsg=(String)session.getAttribute("fmsg");
	if(fmsg!=null)
	{%>
		<div class="sts_f"><p><%=fmsg%></p></div>
	<% }
	session.removeAttribute("fmsg");
	%>	
	<div class="container">
		<table>
		<thead>
			<tr class="header">
				<th>Id</th>
				<th>Name</th>
				<th>TODO</th>
				<th>Status</th>
				<th>Action</th>
			</tr>
			</thead>
			<tbody>
			
			<%
				ToDoDAO dao = new ToDoDAO(DBConnect.getConnect());
				List<ToDoDetails> list= dao.getToDo();
				for(ToDoDetails tododtl : list)
				{%>
					<tr class="content">
					<td><%=tododtl.getId() %></td>
					<td><%=tododtl.getName()%></td>
					<td><%=tododtl.getTodo() %></td>
					<td><%=tododtl.getStatus() %></td>
					<td class="btns">
						<a href="edit.jsp?id=<%=tododtl.getId() %>">Edit</a>
						<a href="delete?id=<%=tododtl.getId()%>">Remove</a>
					</td>
				
			</tr>
				<% 
				}
				%>
			</tbody>
		</table>
	</div>
	
</body>
</html>