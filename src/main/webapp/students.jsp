<%--
  Created by IntelliJ IDEA.
  User: orxancafarli
  Date: 8/15/26
  Time: 4:35 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page import="com.example.Student" %>
<%@ page import="java.util.List" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Students</title>
</head>
<body>

<h1>Students</h1>

<table border="1">

    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Age</th>
    </tr>

    <%
        List<Student> students =
                (List<Student>) request.getAttribute("students");

        for (Student student : students) {
    %>

    <tr>
        <td><%= student.getId() %></td>
        <td><c:out value="${student.name}" /></td>
        <td><%= student.getAge() %></td>
    </tr>

    <%
        }
    %>

</table>

</body>
</html>
