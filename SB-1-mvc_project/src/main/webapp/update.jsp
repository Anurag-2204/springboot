<%@page import="com.Entity.User"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h1>update page</h1>
<%User user =(User) request.getAttribute("user"); %>
<form action="update">
userId:-<input type="text" name="uId" value="<%=user.getuId()%>" readonly="readonly">
userName:<input type="text" name="uName" value="<%=user.getuName()%>">
password:<input type="text" name="uPassword" value="<%=user.getuPassword()%>">
Address:<input type="text" name="uAdd" value="<%=user.getuAdd()%>">
Age:<input type="text" name="age" value="<%=user.getAge()%>">
 <button type="submit">update</button>
</form>
</body>
</html>