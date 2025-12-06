<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Add Student</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>

<body class="container mt-4">

<h2 class="text-center mb-3">Add Student</h2>

<form action="/students/add" method="post">

    <div class="mb-3">
        <label>First Name</label>
        <input type="text" name="fname" class="form-control" required>
    </div>

    <div class="mb-3">
        <label>Last Name</label>
        <input type="text" name="lname" class="form-control" required>
    </div>

    <div class="mb-3">
        <label>Email</label>
        <input type="email" name="mail" class="form-control" required>
    </div>

    <div class="mb-3">
        <label>Mobile</label>
        <input type="text" name="mobile" class="form-control" required>
    </div>

    <button type="submit" class="btn btn-success">Save</button>
    <a href="/students" class="btn btn-secondary">Cancel</a>

</form>

</body>
</html>
