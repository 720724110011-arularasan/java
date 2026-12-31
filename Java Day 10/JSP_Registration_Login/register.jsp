<html><body>
<h2>User Registration</h2>
<form method="post" action="register.jsp">
Username: <input name="username"><br>
Email: <input name="email"><br>
Password: <input type="password" name="password"><br>
<input type="submit" value="Register">
</form>
<%
if(request.getParameter("username") != null) {
    session.setAttribute("user", request.getParameter("username"));
    session.setAttribute("email", request.getParameter("email"));
    session.setAttribute("pass", request.getParameter("password"));
    out.print("Registration Successful");
}
%>
</body></html>
