<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.dto.Matchrequest" %>

<% 
List<Matchrequest> receivedRequests = (List<Matchrequest>) request.getAttribute("receivedRequests"); 
List<Matchrequest> sentRequests = (List<Matchrequest>) request.getAttribute("sentRequests");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Match Requests</title>


<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="bg-light">

<div class="container mt-5">

<div class="card shadow">

<div class="card-header bg-primary text-white">
<h3 class="mb-0">Match Requests</h3>
</div>

<div class="card-body">



<h4 class="mb-3">Received Requests</h4>

<% if(receivedRequests != null && !receivedRequests.isEmpty()) { %>

<div class="table-responsive">

<table class="table table-bordered table-hover">

<thead class="table-dark">

<tr>
<th>Sender</th>
<th>Status</th>
<th>Action</th>
</tr>

</thead>

<tbody>

<% for(Matchrequest m : receivedRequests) { %>

<tr>

<td><%= m.getSenderName() %></td>

<td>

<span class="badge 
<%= "PENDING".equals(m.getStatus()) ? "bg-warning text-dark" :
    "ACCEPTED".equals(m.getStatus()) ? "bg-success" : "bg-danger" %>">

<%= m.getStatus() %>

</span>

</td>

<td>

<% if("PENDING".equals(m.getStatus())) { %>

<a href="<%= request.getContextPath() %>/accept?id=<%= m.getId() %>" 
class="btn btn-success btn-sm">
Accept
</a>

<a href="<%= request.getContextPath() %>/reject?id=<%= m.getId() %>" 
class="btn btn-danger btn-sm">
Reject
</a>

<% } else { %>

<span class="text-muted">No Action</span>

<% } %>

</td>

</tr>

<% } %>

</tbody>

</table>

</div>

<% } else { %>

<div class="alert alert-warning">
No Received Requests
</div>

<% } %>

<hr class="my-4">



<h4 class="mb-3">Sent Requests</h4>

<% if(sentRequests != null && !sentRequests.isEmpty()) { %>

<div class="table-responsive">

<table class="table table-bordered table-striped">

<thead class="table-dark">

<tr>
<th>Receiver</th>
<th>Status</th>
</tr>

</thead>

<tbody>

<% for(Matchrequest m : sentRequests) { %>

<tr>

<td><%= m.getReceiverName() %></td>

<td>

<span class="badge 
<%= "PENDING".equals(m.getStatus()) ? "bg-warning text-dark" :
    "ACCEPTED".equals(m.getStatus()) ? "bg-success" : "bg-danger" %>">

<%= m.getStatus() %>

</span>

</td>

</tr>

<% } %>

</tbody>

</table>

</div>

<% } else { %>

<div class="alert alert-info">
No Sent Requests
</div>

<% } %>

</div>

</div>

</div>


<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>