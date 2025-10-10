<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Login</title>
</head>
<body>
	<form method='POST' action='/LoginProcess'>
		<div align="center" style="margin-top: 150px;">
			<h1> LOGIN </h1>
			<label >Employee ID: </label>
			<input type="text" name="lid" 
			       inputmode="numeric"
			       pattern="[0-9]{6}"
			       maxlength="6"
			       placeholder="Enter 6-digit ID"
			       style="margin-bottom: 15px;"
			       required
			       oninput="this.value = this.value.replace(/[^0-9]/g, '').slice(0, 6);" />
			<br/>
			<label> Password:  </label>
			<input type="password" name="lpassword" placeholder="Password here" style="margin-bottom: 15px;" required />
			<br/>
			<br/>
			<input type="submit" value="Login" style="width: 300px;" /> 
			<br/> 
			<a href ="/RegisterForm">Does not have an account? Sign-up here</a>
			<h6> ${error}</h6>
		</div>
	</form>
	
</body>
</html>