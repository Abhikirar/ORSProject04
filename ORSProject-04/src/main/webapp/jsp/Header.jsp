<%@page import="in.co.rays.controller.ORSView"%>
<%@page import="in.co.rays.BaseBean.UserBean"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<%
	UserBean user = (UserBean) session.getAttribute("user");
	%>
	<%
	if (user != null) {
	%>
	<h3>
		Hi,
		<%=user.getFirstName()%>
		(<%=session.getAttribute("role")%>)
	</h3>

	<a href="#"><b>Add User</b></a>
	<b>|</b>
	<a href="#"><b>User List</b></a>
	<b>|</b>
	<a href="#"><b>Add Role</b></a>
	<b>|</b>
	<a href="#"><b>Role List</b></a>
	<b>|</b>
	<agref-"#"></agref->
	<b>Logout</b>
	</a>
	<%
	} else {
	%>
	<h3>Hi, Guest</h3>
	<a href="<%=ORSView.WELCOME_CTL%>"><b>Welcome</b></a>
	<a href="<%=ORSView.USER_REGISTRATION_CTL%>"><b>User
			Registration</b></a>
	<a href="<%=ORSView.LOGIN_CTL%>"><b>Login</b></a>
	<%
	}
	%>
</body>
</html>