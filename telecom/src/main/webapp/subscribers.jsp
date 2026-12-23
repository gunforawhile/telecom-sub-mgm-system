<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.telecom.model.Subscriber" %>
<%!
  private static String esc(Object o) {
    return String.valueOf(o).replace("&", "&amp;").replace("<", "&lt;")
        .replace(">", "&gt;").replace("\"", "&quot;");
  }
%>
<%
  List<Subscriber> list = (List<Subscriber>) request.getAttribute("subscribers");
  int active = 0;
  for (Subscriber s : list) {
    if ("Active".equalsIgnoreCase(s.getStatus())) active++;
  }
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Subscribers | World Comms Portal</title>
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
      <h1>Subscriber Management</h1>
      <p>All registered subscribers</p>
    </div>
    <a class="btn" href="addSubscriber.jsp">+ Add Subscriber</a>
  </header>

  <div class="content">
    <div class="cards">
      <div class="card"><span>Total subscribers</span><strong><%= list.size() %></strong></div>
      <div class="card"><span>Active</span><strong><%= active %></strong></div>
      <div class="card"><span>Not active</span><strong><%= list.size() - active %></strong></div>
    </div>

    <div class="panel">
      <div class="toolbar">
        <input type="search" id="search" placeholder="Search by ID, name, service or status">
      </div>
      <table>
        <thead>
          <tr><th>ID</th><th>Name</th><th>Service</th><th>Status</th><th>Action</th></tr>
        </thead>
        <tbody id="rows">
<% for (Subscriber s : list) {
     String status = String.valueOf(s.getStatus());
%>
          <tr>
            <td><%= s.getId() %></td>
            <td><%= esc(s.getName()) %></td>
            <td><%= esc(s.getService()) %></td>
            <td><span class="badge badge-<%= esc(status.toLowerCase()) %>"><%= esc(status) %></span></td>
            <td class="actions">
              <a class="btn btn-light btn-sm" href="editSubscriber?id=<%= s.getId() %>">Edit</a>
              <a class="btn btn-danger btn-sm" href="deleteSubscriber?id=<%= s.getId() %>"
                 onclick="return confirm('Delete this subscriber?');">Delete</a>
            </td>
          </tr>
<% } %>
<% if (list.isEmpty()) { %>
          <tr><td colspan="5" class="empty">No subscribers yet.</td></tr>
<% } %>
        </tbody>
      </table>
    </div>
  </div>
</div>

<script>
document.getElementById('search').addEventListener('input', function () {
  var q = this.value.toLowerCase();
  document.querySelectorAll('#rows tr').forEach(function (row) {
    var cells = Array.from(row.cells).slice(0, 4);
    var text = cells.map(function (c) { return c.textContent.trim(); }).join(' ').toLowerCase();
    row.hidden = text.indexOf(q) === -1;
  });
});
</script>

</body>
</html>
