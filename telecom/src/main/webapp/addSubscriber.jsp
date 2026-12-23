<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Add Subscriber | World Comms Portal</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<aside class="sidebar">
  <div class="brand">World Comms<small>Management Portal</small></div>
  <nav>
    <a href="index.jsp">Dashboard</a>
    <a href="subscribers">Subscribers</a>
    <a class="active" href="addSubscriber.jsp">Add Subscriber</a>
  </nav>
</aside>

<div class="main">
  <header class="topbar">
    <div>
      <h1>Add Subscriber</h1>
      <p>Register a new customer</p>
    </div>
  </header>

  <div class="content">
    <form class="form-card" action="addSubscriber" method="post">
      <label for="name">Name</label>
      <input type="text" id="name" name="name" required>

      <label for="service">Service</label>
      <input type="text" id="service" name="service" required>

      <label for="status">Status</label>
      <select id="status" name="status">
        <option>Active</option>
        <option>Suspended</option>
        <option>Inactive</option>
      </select>

      <input type="submit" value="Save">
      <a class="btn btn-light" href="subscribers">Cancel</a>
    </form>
  </div>
</div>

</body>
</html>
