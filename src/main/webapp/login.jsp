
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Login - SlotBook</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<div class="form-container">

    <h2>Login to SlotBook</h2>

    <% if ("invalid".equals(request.getParameter("msg"))) { %>
        <p class="error">Invalid email or password.</p>
    <% } %>

    <% if ("success".equals(request.getParameter("msg"))) { %>
        <p class="success">Registration successful. Please login.</p>
    <% } %>

    <form action="LoginServlet" method="post">

        <input type="email"
               name="email"
               placeholder="Email Address"
               required>

        <input type="password"
               name="password"
               placeholder="Password"
               required>

        <button type="submit">Login</button>

    </form>

    <p>Don't have an account?
        <a href="register.jsp">Register here</a>
    </p>

</div>

</body>
</html>
