package com.campus.controller;

import com.campus.dao.BookingDAO;
import com.campus.dao.ResourceDAO;
import com.campus.model.Booking;
import com.campus.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalDate;

@WebServlet({"/dashboard", "/book", "/myBookings", "/cancel"})
public class BookingServlet extends HttpServlet {
    private final ResourceDAO resourceDAO = new ResourceDAO();
    private final BookingDAO bookingDAO = new BookingDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User u = (User) req.getSession().getAttribute("user");
        try {
            switch (req.getServletPath()) {
                case "/dashboard":
                    req.setAttribute("resources", resourceDAO.getAll());
                    req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req, resp);
                    break;
                case "/book":
                    req.setAttribute("resources", resourceDAO.getAll());
                    req.setAttribute("selected", req.getParameter("resourceId"));
                    req.getRequestDispatcher("/WEB-INF/views/bookResource.jsp").forward(req, resp);
                    break;
                case "/myBookings":
                    req.setAttribute("bookings", bookingDAO.getByUser(u.getId()));
                    req.getRequestDispatcher("/WEB-INF/views/myBookings.jsp").forward(req, resp);
                    break;
                default:
                    resp.sendRedirect(req.getContextPath() + "/dashboard");
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        User u = (User) req.getSession().getAttribute("user");
        try {
            if (req.getServletPath().equals("/cancel")) {
                bookingDAO.cancel(Integer.parseInt(req.getParameter("bookingId")), u.getId());
                redirectWithMsg(req, resp, "Booking cancelled");
                return;
            }

            // ---- /book ----
            String error = null;
            int resourceId = 0;
            Date date = null;
            Time start = null, end = null;
            try {
                resourceId = Integer.parseInt(req.getParameter("resourceId"));
                date = Date.valueOf(req.getParameter("date"));
                start = toTime(req.getParameter("startTime"));
                end = toTime(req.getParameter("endTime"));
            } catch (IllegalArgumentException | NullPointerException e) {
                error = "Please fill all fields correctly.";
            }

            if (error == null) {
                if (date.toLocalDate().isBefore(LocalDate.now())) error = "You cannot book a past date.";
                else if (!end.after(start)) error = "End time must be after start time.";
                else if (bookingDAO.isClash(resourceId, date, start, end))
                    error = "Sorry, this resource is already booked for an overlapping time slot.";
            }

            if (error != null) {
                req.setAttribute("error", error);
                req.setAttribute("resources", resourceDAO.getAll());
                req.setAttribute("selected", String.valueOf(resourceId));
                req.getRequestDispatcher("/WEB-INF/views/bookResource.jsp").forward(req, resp);
                return;
            }

            Booking b = new Booking();
            b.setUserId(u.getId());
            b.setResourceId(resourceId);
            b.setBookingDate(date);
            b.setStartTime(start);
            b.setEndTime(end);
            b.setPurpose(req.getParameter("purpose"));
            bookingDAO.add(b);
            redirectWithMsg(req, resp, "Booking request submitted. Waiting for admin approval.");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private Time toTime(String s) {
        return Time.valueOf(s.length() == 5 ? s + ":00" : s);   // "HH:mm" -> "HH:mm:ss"
    }

    private void redirectWithMsg(HttpServletRequest req, HttpServletResponse resp, String msg) throws IOException {
        resp.sendRedirect(req.getContextPath() + "/myBookings?msg=" + URLEncoder.encode(msg, StandardCharsets.UTF_8));
    }
}
