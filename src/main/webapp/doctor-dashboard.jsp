
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.slotbook.model.Appointment" %>
<%@ page import="com.slotbook.model.Provider" %>

<%
    Provider doctor = (Provider) session.getAttribute("provider");

    if (doctor == null ||
        !"DOCTOR".equals(session.getAttribute("role"))) {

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
    <title>Doctor Dashboard - SlotBook</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<div class="container">

    <h2>Doctor Dashboard</h2>

    <p>Welcome, Dr. <%= doctor.getName() %></p>

    <p>
        <strong>Specialization:</strong>
        <%= doctor.getSpecialization() %>
    </p>

    <p>
        <strong>Email:</strong>
        <%= doctor.getEmail() %>
    </p>

    <p>
        <strong>Available Days:</strong>
        <%= doctor.getAvailableDays() %>
    </p>

    <p>
        <strong>Available Time:</strong>
        <%= doctor.getAvailableTime() %>
    </p>

    <a href="LogoutServlet" class="btn">Logout</a>

    <h3>My Appointments</h3>

    <% if (appointments != null && !appointments.isEmpty()) { %>

        <p>
            Total Appointments: <%= appointments.size() %>
        </p>

        <table>

            <tr>
                <th>ID</th>
                <th>Customer</th>
                <th>Service</th>
                <th>Date</th>
                <th>Time</th>
                <th>Status</th>
            </tr>

            <% for (Appointment a : appointments) { %>

                <tr>

                    <td><%= a.getAppointmentId() %></td>

                    <td><%= a.getCustomerName() %></td>

                    <td><%= a.getServiceName() %></td>

                    <td><%= a.getAppointmentDate() %></td>

                    <td><%= a.getAppointmentTime() %></td>

                    <td><%= a.getStatus() %></td>

                </tr>

            <% } %>

        </table>

    <% } else { %>

        <p class="error">
            No appointments found.
        </p>

    <% } %>

</div>

</body>
</html>
