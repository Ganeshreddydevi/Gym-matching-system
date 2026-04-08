<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gym User Registration</title>


<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

</head>
<body class="bg-light">

<div class="container mt-5">

<div class="row justify-content-center">

<div class="col-md-6">

<div class="card shadow">

<div class="card-header bg-primary text-white text-center">
<h3>Gym User Registration</h3>
</div>

<div class="card-body">

<% if(request.getAttribute("error") != null){ %>
<div class="alert alert-danger">
<%= request.getAttribute("error") %>
</div>
<% } %>

<form action="RegistrationServlet" method="post">

<div class="mb-3">
<label class="form-label">Name</label>
<input type="text" name="name" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Age</label>
<input type="number" name="age" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Gym</label>
<input type="text" name="gym" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Experience</label>
<input type="text" name="experience" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Workout Time</label>
<input type="text" name="workoutTime" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Frequency</label>
<input type="text" name="frequency" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Goals</label>
<input type="text" name="goals" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Training Style</label>
<input type="text" name="trainingStyle" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Username</label>
<input type="text" name="username" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Password</label>
<input type="password" name="password" class="form-control" required>
</div>

<div class="d-grid">
<button type="submit" class="btn btn-success">Register</button>
</div>

</form>

<div class="text-center mt-3">
<a href="login.jsp">Already have an account? Login</a>
</div>

</div>

</div>

</div>

</div>

</div>


<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>