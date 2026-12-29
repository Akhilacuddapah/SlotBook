
package com.slotbook.servlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.slotbook.dao.AppointmentDAO;
import com.slotbook.model.Appointment;
import com.slotbook.model.User;

@WebServlet("/AppointmentServlet")
public class AppointmentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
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

        AppointmentDAO dao = new AppointmentDAO();

        ArrayList<Appointment> list = dao.getAppointmentsByUser(user.getUserId());

        request.setAttribute("appointments", list);

        request.getRequestDispatcher("my-appointments.jsp").forward(request, response);
    }


    protected void doPost(HttpServletRequest request,HttpServletResponse response)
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

            int appointmentId = Integer.parseInt(
                request.getParameter("appointmentId")
            );

            AppointmentDAO dao = new AppointmentDAO();

            dao.cancelAppointment(appointmentId,user.getUserId()
            );

            response.sendRedirect("AppointmentServlet?msg=updated");

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect("AppointmentServlet?msg=error");
        }
    }
}
