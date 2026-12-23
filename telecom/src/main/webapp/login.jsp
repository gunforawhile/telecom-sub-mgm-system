<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Login | World Comms Portal</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<aside class="sidebar">
  <div class="brand">World Comms<small>Management Portal</small></div>
</aside>

<div class="main">
  <header class="topbar">
    <div>
      <h1>Login</h1>
      <p>Sign in to the World Comms Portal</p>
    </div>
  </header>

  <div class="content">
    <form class="form-card" action="login" method="post">
      <label for="username">Username</label>
      <input type="text" id="username" name="username" autocomplete="username" required autofocus>

      <label for="password">Password</label>
      <input type="password" id="password" name="password" autocomplete="current-password" required>

      <input type="submit" value="Login">
    </form>
  </div>
</div>

</body>
</html>
