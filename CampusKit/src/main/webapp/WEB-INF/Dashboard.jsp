<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Dashboard</title>

<script>
    // Automatically check session validity every few seconds
    setInterval(() => {
        fetch("/Dashboard", { method: "HEAD" })
            .then(response => {
                if (response.redirected) {
                    alert("Session expired. You will be logged out.");
                    window.location.href = "/LoginForm";
                }
            })
            .catch(() => {
                alert("Session expired. You will be logged out.");
                window.location.href = "/LoginForm";
            });
    }, 3000); //seconds to check
</script>
</head>
<body>
    <h1> Dashboard </h1>
    <h3> First Name: ${firstName}</h3>
    <h3> Last Name: ${lastName}</h3>
    <h3> Employee ID in session: ${employee_id}</h3>
    <h3> Password in session: ${password}</h3>
    
    <a href="/Logout">Logout</a>
</body>
</html>
