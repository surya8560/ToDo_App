<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="Styles/style.css">
</head>
<body>
	<%@ include file="component/nav.jsp" %>
	<div class="outer">
		<form action="login" method="post">
			<h1>login here</h1>
			<label for="email">Email</label>
			<input type="email" placeholder="enter your email" id="email">
			<label for="pass">Password</label>
			<input type="password" placeholder="enter your password" id="pass">
		</form>
		<div class="footer">
			<p>Don't have an account?</p>
			<a>signup</a>
		</div>
	</div>
</body>
</html>