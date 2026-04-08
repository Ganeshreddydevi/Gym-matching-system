<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.dto.Gym" %>

<%
Gym user = (Gym) session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Profile</title>


<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="bg-light">

<div class="container mt-5">

<div class="row justify-content-center">

<div class="col-md-6">

<div class="card shadow">

<div class="card-header bg-warning text-dark text-center">
<h3>Update Profile</h3>
</div>

<div class="card-body">

<form action="UpdateServlet" method="post">

<input type="hidden" name="id" value="<%= user.getId() %>">

<div class="mb-3">
<label class="form-label">Name</label>
<input type="text" name="name" value="<%= user.getName() %>" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Age</label>
<input type="number" name="age" value="<%= user.getAge() %>" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Gym</label>
<input type="text" name="gym" value="<%= user.getGym() %>" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Experience</label>
<input type="text" name="experience" value="<%= user.getExperience() %>" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Workout Time</label>
<input type="text" name="workoutTime" value="<%= user.getWorkoutTime() %>" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Frequency</label>
<input type="text" name="frequency" value="<%= user.getFrequency() %>" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Goals</label>
<input type="text" name="goals" value="<%= user.getGoals() %>" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Training Style</label>
<input type="text" name="trainingStyle" value="<%= user.getTrainingStyle() %>" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Username</label>
<input type="text" name="username" value="<%= user.getUsername() %>" class="form-control" required>
</div>

<div class="mb-3">
<label class="form-label">Password</label>
<input type="password" name="password" value="<%= user.getPassword() %>" class="form-control" required>
</div>

<div class="d-grid">
<button type="submit" class="btn btn-warning">
Update Profile
</button>
</div>

</form>

<div class="text-center mt-3">
<a href="dashboard" class="btn btn-secondary">
Back to Dashboard
</a>
</div>

</div>

</div>

</div>

</div>

</div>


<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>