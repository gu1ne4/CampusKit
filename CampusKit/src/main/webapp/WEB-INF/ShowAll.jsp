<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>
</head>
<body>

	<h1>ALL REGISTERED USERS:</h1>
	<hr/>
	
<c:forEach items="${allUsers}" var="user">
    <p>
    	<b>Name:</b> ${user.firstName} ${user.lastName}<br/>
        <b>Employee ID:</b> ${user.employeeId}<br/>
        <b>Password:</b> ${user.password}<br/>
        <b>Status:</b> ${user.status}
    </p>

    <form method="POST" action="/User/Delete/${user.pk}">
        <button type="submit">Delete</button>
    </form>

    <form method="GET" action="/User/Update/${user.pk}">
        <button type="submit">Update</button>
    </form>

    <hr/>
</c:forEach>
	

</body>
</html>