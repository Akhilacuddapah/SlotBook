
package com.slotbook.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.slotbook.dao.UserDAO;
import com.slotbook.dao.ProviderDAO;
import com.slotbook.model.User;
import com.slotbook.model.Provider;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // STEP 1: Check doctor login
        ProviderDAO providerDAO = new ProviderDAO();

        Provider doctor = providerDAO.loginDoctor(email, password);

        if (doctor != null) {

            HttpSession session = request.getSession();

            session.setAttribute("provider", doctor);
            session.setAttribute("role", "DOCTOR");

            response.sendRedirect("DoctorServlet");

            return;
        }

        // STEP 2: Check customer/admin login
        UserDAO userDAO = new UserDAO();

        User user = userDAO.loginUser(email, password);

        if (user != null) {

            HttpSession session = request.getSession();

            session.setAttribute("user", user);
            session.setAttribute("role", user.getRole());

            // Admin login
            if ("ADMIN".equals(user.getRole())) {

                response.sendRedirect("AdminServlet");

            }

            // Customer login
            else {

                response.sendRedirect("ProviderServlet");

            }

        } else {

            // Invalid credentials
            response.sendRedirect("login.jsp?msg=invalid");

        }
    }
}
