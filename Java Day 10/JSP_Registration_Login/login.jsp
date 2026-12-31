<html><body>
<h2>User Login</h2>
<form method="post" action="login.jsp">
Username: <input name="username"><br>
Password: <input type="password" name="password"><br>
<input type="submit" value="Login">
</form>
<%
if(request.getParameter("username") != null) {
    String u = request.getParameter("username");
    String p = request.getParameter("password");
    if(u.equals(session.getAttribute("user")) && p.equals(session.getAttribute("pass"))) {
        session.setAttribute("login", u);
        response.sendRedirect("welcome.jsp");
        return;
    } else {
        out.print("Invalid Username or Password");
    }
}
%>
</body></html>
