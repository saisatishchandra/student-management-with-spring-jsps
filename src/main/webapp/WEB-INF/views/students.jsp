<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Students List</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>

<body class="container mt-4">
<h2 class="text-center mb-3">All Students</h2>

<a href="/students/add" class="btn btn-primary mb-3">Add Student</a>

<table class="table table-bordered">
    <thead>
    <tr>
        <th>ID</th>
        <th>First Name</th>
        <th>Last Name</th>
        <th>Email</th>
        <th>Mobile</th>
        <th>Actions</th>
    </tr>
    </thead>

    <tbody>
    <c:forEach var="s" items="${students}">
        <tr>
            <td>${s.studentId}</td>
            <td>${s.fname}</td>
            <td>${s.lname}</td>
            <td>${s.mail}</td>
            <td>${s.mobile}</td>
            <td>
                <a href="/students/edit/${s.studentId}" class="btn btn-warning btn-sm">Edit</a>
                <a href="/students/delete/${s.studentId}" class="btn btn-danger btn-sm"
                   onclick="return confirm('Delete student?')">Delete</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

</body>
</html>
