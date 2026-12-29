
package com.slotbook.servlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.slotbook.dao.ProviderDAO;
import com.slotbook.model.Provider;
import com.slotbook.model.User;

@WebServlet("/ProviderServlet")
public class ProviderServlet extends HttpServlet {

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

        ProviderDAO dao = new ProviderDAO();

        ArrayList<Provider> providers = dao.getAllProviders();

        request.setAttribute("providers", providers);

        request.getRequestDispatcher("providers.jsp").forward(request, response);
    }
}
