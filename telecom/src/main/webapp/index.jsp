<% String role = (String) session.getAttribute("role"); %>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Dashboard | World Comms Portal</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<aside class="sidebar">
  <div class="brand">World Comms<small>Management Portal</small></div>
  <nav>
    <a class="active" href="index.jsp">Dashboard</a>
    <a href="subscribers">Subscribers</a>

	<%
if("ADMIN".equals(role)
 || 
   "STAFF".equals(role)){
%>

<a href="addSubscriber.jsp">
Add Subscriber
</a>

<%
}
%>

  </nav>
</aside>

<div class="main">
  <header class="topbar">
    <div>
      <h1>Dashboard</h1>
      <p>Welcome to the Telecom Management Portal.</p>
    </div>

    <div style="text-align: right;">
      <a class="btn" href="logout">Log out</a>
    </div>
  </header>

  <div class="content">
    <div class="cards">
      <div class="card">
        <h3>Subscriber Management</h3>
        <p>View, edit and delete subscriber records.</p>
        <a class="btn" href="subscribers">Manage Subscribers</a>
      </div>
      <div class="card">
        <h3>New Subscriber</h3>
        <p>Register a customer and assign a service.</p>
        <a class="btn btn-light" href="addSubscriber.jsp">Add Subscriber</a>
      </div>
    </div>
  </div>
</div>

</body>
</html>
