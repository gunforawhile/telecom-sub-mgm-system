<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.telecom.model.Subscriber" %>
<%!
  private static String esc(Object o) {
    return String.valueOf(o).replace("&", "&amp;").replace("<", "&lt;")
        .replace(">", "&gt;").replace("\"", "&quot;");
  }
%>
<%
  Subscriber s = (Subscriber) request.getAttribute("subscriber");
  String current = String.valueOf(s.getStatus());
  java.util.List<String> statuses = new java.util.ArrayList<>(
      java.util.Arrays.asList("Active", "Suspended", "Inactive"));
  if (!statuses.contains(current)) statuses.add(0, current);
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Edit Subscriber | World Comms Portal</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<aside class="sidebar">
  <div class="brand">World Comms<small>Management Portal</small></div>
  <nav>
    <a href="index.jsp">Dashboard</a>
    <a class="active" href="subscribers">Subscribers</a>
    <a href="addSubscriber.jsp">Add Subscriber</a>
  </nav>
</aside>

<div class="main">
  <header class="topbar">
    <div>
      <h1>Edit Subscriber</h1>
      <p>Update subscriber details</p>
    </div>
  </header>

  <div class="content">
    <form class="form-card" action="updateSubscriber" method="post">
      <input type="hidden" name="id" value="<%= s.getId() %>">
      <label for="name">Name</label>
      <input type="text" id="name" name="name" value="<%= esc(s.getName()) %>" required>

      <label for="service">Service</label>
      <input type="text" id="service" name="service" value="<%= esc(s.getService()) %>" required>

      <label for="status">Status</label>
      <select id="status" name="status">
<% for (String option : statuses) { %>
        <option <%= option.equals(current) ? "selected" : "" %>><%= esc(option) %></option>
<% } %>
      </select>

      <input type="submit" value="Update">
      <a class="btn btn-light" href="subscribers">Cancel</a>
    </form>
  </div>
</div>

</body>
</html>
