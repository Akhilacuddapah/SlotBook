
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.slotbook.model.Provider" %>
<%@ page import="com.slotbook.model.User" %>

<% 
    User loggedUser = (User) session.getAttribute("user");

    if (loggedUser == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    @SuppressWarnings("unchecked")
    ArrayList<Provider> providers =
        (ArrayList<Provider>) request.getAttribute("providers");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Providers - SlotBook</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<div class="container">

    <h2>Welcome, <%= loggedUser.getName() %></h2>

    <h3>Available Providers</h3>

    <a href="AppointmentServlet" class="btn">
        My Appointments
    </a>

    <a href="LogoutServlet" class="btn">
        Logout
    </a>

    <div class="provider-list">

        <% if (providers != null) {
            for (Provider p : providers) { %>

            <div class="card">

                <h3><%= p.getName() %></h3>

                <p>Specialization:
                    <%= p.getSpecialization() %>
                </p>

                <p>Available Days:
                    <%= p.getAvailableDays() %>
                </p>

                <p>Available Time:
                    <%= p.getAvailableTime() %>
                </p>

                <a href="book-appointment.jsp?providerId=<%= p.getProviderId() %>"
                   class="btn">
                    Book Appointment
                </a>

            </div>

        <%  }
        } %>

    </div>

</div>

</body>
</html>
