
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.slotbook.model.Appointment" %>
<%@ page import="com.slotbook.model.User" %>

<%
    User user = (User) session.getAttribute("user");

    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    @SuppressWarnings("unchecked")
    ArrayList<Appointment> appointments =
        (ArrayList<Appointment>) request.getAttribute("appointments");
%>

<!DOCTYPE html>
<html>
<head>
    <title>My Appointments</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<div class="container">

    <h2>My Appointments</h2>

    <a href="ProviderServlet" class="btn">Book Another</a>
    <a href="LogoutServlet" class="btn">Logout</a>

    <% if ("booked".equals(request.getParameter("msg"))) { %>
        <p class="success">Appointment booked successfully!</p>
    <% } %>

    <table>

        <tr>
            <th>ID</th>
            <th>Provider</th>
            <th>Service</th>
            <th>Date</th>
            <th>Time</th>
            <th>Status</th>
            <th>Action</th>
        </tr>

        <% if (appointments != null) {
            for (Appointment a : appointments) { %>

            <tr>

                <td><%= a.getAppointmentId() %></td>

                <td><%= a.getProviderName() %></td>

                <td><%= a.getServiceName() %></td>

                <td><%= a.getAppointmentDate() %></td>

                <td><%= a.getAppointmentTime() %></td>

                <td><%= a.getStatus() %></td>

                <td>

                    <% if ("PENDING".equals(a.getStatus())) { %>

                        <form action="AppointmentServlet" method="post">

                            <input type="hidden"
                                   name="appointmentId"
                                   value="<%= a.getAppointmentId() %>">

                            <button type="submit"
                                    class="danger">
                                Cancel
                            </button>

                        </form>

                    <% } else { %>
                        -
                    <% } %>

                </td>

            </tr>

        <%  }
        } %>

    </table>

    <% if (appointments == null || appointments.isEmpty()) { %>
        <p>No appointments found.</p>
    <% } %>

</div>

</body>
</html>
