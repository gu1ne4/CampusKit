<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Register Form</title>
<script>
function validatePasswords() {
    const password = document.getElementById("password");
    const confirm = document.getElementById("confirmPassword");
    const errorMsg = document.getElementById("passwordError");

    if (confirm.value !== password.value) {
        confirm.setCustomValidity("Please enter password again");
        errorMsg.textContent = "Please make sure the password you enter both times is the same.";
        errorMsg.style.color = "red";
    } else {
        confirm.setCustomValidity("");
        errorMsg.textContent = "Passwords match ✅";
        errorMsg.style.color = "green";
    }
}


function togglePassword(id, iconId) {
    const field = document.getElementById(id);
    const icon = document.getElementById(iconId);
    if (field.type === "password") {
        field.type = "text";
        icon.textContent = "🙈";
    } else {
        field.type = "password";
        icon.textContent = "👁️";
    }
}

</script>
</head>
<body>
    <form method="POST" action="/RegisterProcess">
                <div align="center" style="margin-top: 150px;">
            <h1> REGISTER </h1>

            <!-- Employee ID (numbers only) -->
            <label>Employee ID:</label>
			<input type="text" name="employeeId"
			       inputmode="numeric"
			       pattern="[0-9]{6}"
			       maxlength="6"
			       placeholder="Enter 6-digit ID"
			       style="margin-bottom: 15px;"
			       required
			       oninput="this.value = this.value.replace(/[^0-9]/g, '').slice(0, 6);" />
            <br/>

            <!-- First Name -->
            <label>First Name:</label>
            <input type="text" name="firstName" placeholder="Enter First Name"
                   style="margin-bottom: 15px;" required />
            <br/>

            <!-- Last Name -->
            <label>Last Name:</label>
            <input type="text" name="lastName" placeholder="Enter Last Name"
                   style="margin-bottom: 15px;" required />
            <br/>

            <!-- Password -->
            <label>Password:</label>
            <div style="display:inline-block; position:relative;">
                <input type="password" id="password" name="password" placeholder="Password here"
                       style="margin-bottom: 15px; padding-right: 30px;" required 
                       oninput="validatePasswords()" />

            </div>
            <br/>

            <!-- Confirm Password -->
            <label>Re-enter Password:</label>
            <div style="display:inline-block; position:relative;">
                <input type="password" id="confirmPassword" placeholder="Re-enter Password"
                       style="margin-bottom: 5px; padding-right: 30px;" required 
                       oninput="validatePasswords()" />

            </div>

            <div id="passwordError" style="font-size: 12px; margin-bottom: 10px;"></div>

            <!-- Hidden status -->
            <input type="text" name="status" value="active" hidden />

            <!-- Submit -->
            <input type="submit" value="Register" style="width: 300px;" />
            <br/> 

            <a href="/LoginForm">Already have an account? Log-in here</a>
            <h6>${error}</h6>
        </div>
    </form>
</body>
</html>
