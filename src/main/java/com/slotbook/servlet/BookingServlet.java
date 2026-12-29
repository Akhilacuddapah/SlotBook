
package com.slotbook.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.slotbook.dao.AppointmentDAO;
import com.slotbook.model.Appointment;
import com.slotbook.model.User;

@WebServlet("/BookingServlet")
public class BookingServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
                          throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        if (!"CUSTOMER".equals(user.getRole())) {
            response.sendRedirect("AdminServlet");
            return;
        }

        try {

            int providerId = Integer.parseInt(
                request.getParameter("providerId")
            );

            String serviceName = request.getParameter("serviceName");
            String date = request.getParameter("date");
            String time = request.getParameter("time");

            Appointment appointment = new Appointment();

            appointment.setUserId(user.getUserId());
            appointment.setProviderId(providerId);
            appointment.setServiceName(serviceName);
            appointment.setAppointmentDate(date);

            // HTML time input returns HH:mm
            // MySQL TIME needs HH:mm:ss
            if (time.length() == 5) {
                time = time + ":00";
            }

            appointment.setAppointmentTime(time);

            AppointmentDAO dao = new AppointmentDAO();

            boolean result = dao.bookAppointment(appointment);

            if (result) {

                response.sendRedirect("AppointmentServlet?msg=booked");

            } else {

                response.sendRedirect("book-appointment.jsp?msg=unavailable");
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect("book-appointment.jsp?msg=error");
        }
    }
}
