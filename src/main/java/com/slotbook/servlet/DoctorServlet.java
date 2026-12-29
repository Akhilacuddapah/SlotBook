
package com.slotbook.servlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.slotbook.model.Provider;
import com.slotbook.model.Appointment;
import com.slotbook.dao.AppointmentDAO;

@WebServlet("/DoctorServlet")
public class DoctorServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check login session
        if (session == null ||
            !"DOCTOR".equals(session.getAttribute("role"))) {

            response.sendRedirect("login.jsp");
            return;
        }

        // Get logged-in doctor
        Provider doctor =
            (Provider) session.getAttribute("provider");

        if (doctor == null) {
            session.invalidate();
            response.sendRedirect("login.jsp");
            return;
        }

        // Fetch doctor's appointments
        AppointmentDAO appointmentDAO = new AppointmentDAO();

        ArrayList<Appointment> appointments =
            appointmentDAO.getDoctorAppointments(
                doctor.getProviderId()
            );

        request.setAttribute("doctor", doctor);
        request.setAttribute("appointments", appointments);

        // Open doctor dashboard
        request.getRequestDispatcher(
            "doctor-dashboard.jsp"
        ).forward(request, response);
    }
}
