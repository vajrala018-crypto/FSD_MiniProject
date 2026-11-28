package com.campus.controller;

import com.campus.dao.BookingDAO;
import com.campus.dao.ResourceDAO;
import com.campus.model.Resource;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    private final BookingDAO bookingDAO = new BookingDAO();
    private final ResourceDAO resourceDAO = new ResourceDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("bookings", bookingDAO.getAll());
            req.setAttribute("resources", resourceDAO.getAll());
            req.getRequestDispatcher("/WEB-INF/views/adminPanel.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        try {
            if ("approve".equals(action)) {
                bookingDAO.updateStatus(Integer.parseInt(req.getParameter("bookingId")), "APPROVED");
            } else if ("reject".equals(action)) {
                bookingDAO.updateStatus(Integer.parseInt(req.getParameter("bookingId")), "REJECTED");
            } else if ("addResource".equals(action)) {
                Resource r = new Resource();
                r.setName(req.getParameter("name"));
                r.setType(req.getParameter("type"));
                r.setCapacity(Integer.parseInt(req.getParameter("capacity")));
                r.setLocation(req.getParameter("location"));
                resourceDAO.add(r);
            }
        } catch (NumberFormatException ignored) {
            // bad input: just reload the panel
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        resp.sendRedirect(req.getContextPath() + "/admin");
    }
}
