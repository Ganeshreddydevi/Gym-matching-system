<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.dto.Gym" %>

<%
List<Gym> users = (List<Gym>) request.getAttribute("users");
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
<title>Gym Users</title>


<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="bg-light">

<div class="container mt-5">

<div class="card shadow">

<div class="card-header bg-primary text-white">
<h4 class="mb-0">Available Gym Users</h4>
</div>

<div class="card-body">

<% if(users != null && !users.isEmpty()) { %>

<div class="table-responsive">

<table class="table table-bordered table-hover">

<thead class="table-dark">

<tr>
<th>Name</th>
<th>Gym</th>
<th>Action</th>
</tr>

</thead>

<tbody>

<% for(Gym g : users) { %>

<tr>

<td><%= g.getName() %></td>

<td><%= g.getGym() %></td>

<td>

<a href="sendMatch?receiverId=<%= g.getId() %>" 
class="btn btn-success btn-sm">
Send Match
</a>

<a href="<%= request.getContextPath() %>/requests" 
class="btn btn-info btn-sm">
View Requests
</a>

</td>

</tr>

<% } %>

</tbody>

</table>

</div>

<div class="mt-3">

<a href="update.jsp" class="btn btn-warning">
Update Profile
</a>

<a href="<%= request.getContextPath() %>/delete?id=<%= user.getId() %>" 
class="btn btn-danger">
Delete Account
</a>

<a href="logout" class="btn btn-secondary">
Logout
</a>

</div>

<% } else { %>

<div class="alert alert-warning">
No other users found.
</div>

<% } %>

</div>

</div>

</div>


<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>