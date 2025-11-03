<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style >
	*{
		box-sizing: border-box;
		padding: 0px;
		margin: 0px;
	}
	nav{
	height: 15vh;
	background-color: navy;
	color: white;
	display: flex;
	justify-content: flex-start;
	align-items:center;
	gap:50px;
	}
	nav>ol{
	display: flex;
	gap:30px;
	}
	nav>ol>li{
	list-style: none;
	font-size: 20px;
	}
	nav>ol>li>a{
	color: white;
	text-decoration: none;
	}
	li>a:hover{
	color: gray;
	}
	nav>h2{
	margin-left: 10px;
	font-size: 35px;
	}
	nav>input {
	padding: 10px;
	border-radius: 10px;
	}
	
</style>

</head>
<body>
	<nav>
		<h2>ToDo-App</h2>
		<ol>
			<li><a href="index.jsp">Home</a></li>
			<li><a href="add.jsp">AddToDo</a></li>
		</ol>
		<input type="search" placeholder="Search...">
	</nav>
</body>
</html>