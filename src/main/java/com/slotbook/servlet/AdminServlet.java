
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

@WebServlet("/AdminServlet")
public class AdminServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        if (!"ADMIN".equals(user.getRole())) {
            response.sendRedirect("ProviderServlet");
            return;
        }

        AppointmentDAO dao = new AppointmentDAO();

        ArrayList<Appointment> list = dao.getAllAppointments();

        request.setAttribute("appointments", list);

        request.getRequestDispatcher("admin-dashboard.jsp")
               .forward(request, response);
    }


    protected void doPost(HttpServletRequest request,HttpServletResponse response)
                          throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        if (!"ADMIN".equals(user.getRole())) {
            response.sendRedirect("ProviderServlet");
            return;
        }

        try {

            int appointmentId = Integer.parseInt(
                request.getParameter("appointmentId")
            );

            String status = request.getParameter("status");

            if (!"APPROVED".equals(status)
                    && !"REJECTED".equals(status)) {

                response.sendRedirect("AdminServlet");
                return;
            }

            AppointmentDAO dao = new AppointmentDAO();

            dao.updateAppointmentStatus(appointmentId, status);

            response.sendRedirect("AdminServlet?msg=updated");

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect("AdminServlet?msg=error");
        }
    }
}
