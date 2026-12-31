<html><body>
<%
String u = (String) session.getAttribute("login");
if(u != null) out.print("<h2>Welcome " + u + "</h2>");
else response.sendRedirect("login.jsp");
%>
</body></html>
