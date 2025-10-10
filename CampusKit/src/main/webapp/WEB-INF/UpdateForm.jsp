<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>UPDATE USER</h1>
	<hr/>
	
	<form action="/User/Update" method="POST">
		
		<input type="hidden" value="${user.pk}" name="id">
		
		<label>First Name:</label>
		<input type="text" value="${user.firstName}" name="firstName">
		<br/>
		<label>Last Name:</label>
		<input type="text" value="${user.lastName}" name="lastName">
		<br/>
		<label>Password:</label>
		<input type="password" value="${user.password}" name="password">
		
		<button type="submit">Update</button>
	</form>

</body>
</html>
