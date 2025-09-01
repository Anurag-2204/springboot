<%@page import="com.Entity.User"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<script type="text/javascript">
	function deleteFunc() {
		alert("This is Delete Fucntion");
		document.mypage.action = "del";
		document.mypage.submit();
	}

	function EditFunk() {

		alert("THis is Edit function");
		document.mypage.action = "edit";
		document.mypage.submit();

	}
</script>
</head>
<body>
<h2>${message}</h2>
    <a href="index.jsp">Go to Login</a>
    <h2>${data}</h2>
    <form name="mypage">

		<%
			List<User> user = (List<User>) request.getAttribute("msg");
		%>

		<table border="2" style="color: red">
			<thead>
				<tr>
					<th>Select</th>
					<th>Uid</th>
					<th>Uname</th>
					<th>upassword</th>
					<th>uaddress</th>
					<th>age</th>
					<th>Edit</th>
					<th>Delete</th>

				</tr>
			</thead>

			<tbody>
    <%
        for (User usr : user) {
    %>
        <tr>
            <td><input type="radio" name="uid" value="<%=usr.getuId()%>"></td>
            <td><%=usr.getuId()%></td>
            <td><%=usr.getuName()%></td>
            <td><%=usr.getuPassword()%></td>
            <td><%=usr.getuAdd()%></td>
            <td><%=usr.getAge()%></td>
            <td><button type="button" onclick="EditFunk()">Edit</button></td>
            <td><button type="button" onclick="deleteFunc()">Delete</button></td>
        </tr>
    <%
        }
    %>
</tbody>


		</table>
	</form>
</body>
</html>