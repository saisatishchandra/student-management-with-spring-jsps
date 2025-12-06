<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Edit Student</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>

<body class="container mt-4">

<h2 class="text-center mb-3">Edit Student</h2>

<form action="/students/update/${student.studentId}" method="post">

    <div class="mb-3">
        <label>First Name</label>
        <input type="text" name="fname" value="${student.fname}" class="form-control" required>
    </div>

    <div class="mb-3">
        <label>Last Name</label>
        <input type="text" name="lname" value="${student.lname}" class="form-control" required>
    </div>

    <div class="mb-3">
        <label>Email</label>
        <input type="email" name="mail" value="${student.mail}" class="form-control" required>
    </div>

    <div class="mb-3">
        <label>Mobile</label>
        <input type="text" name="mobile" value="${student.mobile}" class="form-control" required>
    </div>

    <button type="submit" class="btn btn-warning">Update</button>
    <a href="/students" class="btn btn-secondary">Cancel</a>

</form>

</body>
</html>
