
<%@ page import="com.slotbook.model.User" %>

<%
    User user = (User) session.getAttribute("user");

    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String providerId = request.getParameter("providerId");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Book Appointment</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="form-container">

    <h2>Book Appointment</h2>

    <% if ("unavailable".equals(request.getParameter("msg"))) { %>
        <p class="error">This time slot is already booked.</p>
    <% } %>

    <% if ("error".equals(request.getParameter("msg"))) { %>
        <p class="error">Invalid booking details.</p>
    <% } %>

    <form action="BookingServlet" method="post">

        <input type="hidden"
               name="providerId"
               value="<%= providerId == null ? "" : providerId %>">

        <label>Service Name</label>

        <input type="text"
               name="serviceName"
               placeholder="Enter service"
               required>

        <label>Appointment Date</label>

        <input type="date"
               name="date"
               required>

        <label>Appointment Time</label>

        <input type="time"
               name="time"
               required>

        <button type="submit">Confirm Booking</button>

    </form>

    <a href="ProviderServlet">Back to Providers</a>

</div>

</body>
</html>
