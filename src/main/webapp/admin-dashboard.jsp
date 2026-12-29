
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.slotbook.model.Appointment" %>
<%@ page import="com.slotbook.model.User" %>

<%
    User admin = (User) session.getAttribute("user");

    if (admin == null || !"ADMIN".equals(admin.getRole())) {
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
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<div class="container">

    <h2>Admin Dashboard</h2>

    <p>Welcome, <%= admin.getName() %></p>

    <a href="LogoutServlet" class="btn">Logout</a>

    <h3>All Appointments</h3>

    <% if ("updated".equals(request.getParameter("msg"))) { %>
        <p class="success">Appointment status updated.</p>
    <% } %>

    <table>

        <tr>
            <th>ID</th>
            <th>Customer</th>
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

                <td><%= a.getCustomerName() %></td>

                <td><%= a.getProviderName() %></td>

                <td><%= a.getServiceName() %></td>

                <td><%= a.getAppointmentDate() %></td>

                <td><%= a.getAppointmentTime() %></td>

                <td><%= a.getStatus() %></td>

                <td>

                    <% if ("PENDING".equals(a.getStatus())) { %>

                        <form action="AdminServlet" method="post">

                            <input type="hidden"
                                   name="appointmentId"
                                   value="<%= a.getAppointmentId() %>">

                            <button type="submit"
                                    name="status"
                                    value="APPROVED">
                                Approve
                            </button>

                            <button type="submit"
                                    name="status"
                                    value="REJECTED"
                                    class="danger">
                                Reject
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

</div>

</body>
</html>
