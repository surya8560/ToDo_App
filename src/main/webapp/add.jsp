<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="Styles/add.css">
</head>
<body>
	<%@ include file="component/nav.jsp" %>
	<div class="outer">
		<div class="inner">
			<h3>Add Your ToDo Here</h3>
			<form action="add_todo" method="post">
			<label for="name">Name</label>
			<input type="text" placeholder="enter your Name" id="name" name="name">
			<label for="todo">ToDo</label>
			<input type="text" placeholder="enter your Task" id="todo" name="todo">
			<label for="sts">Status</label>
			<select name="status">
				<option>--Select Option--</option>
				<option value="complete">Complete</option>
				<option value="pending">Pending</option>
			</select>
			<div class="btn">
				<input type="submit" value="Add ToDo">
			</div>
			</form>
		</div>
	</div>
	
</body>
</html>