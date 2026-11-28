package com.campus.controller;

import com.campus.dao.UserDAO;
import com.campus.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private final UserDAO dao = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s != null && s.getAttribute("user") != null) {
            User u = (User) s.getAttribute("user");
            resp.sendRedirect(req.getContextPath() + ("ADMIN".equals(u.getRole()) ? "/admin" : "/dashboard"));
            return;
        }
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String name = trim(req.getParameter("name"));
        String rollNo = trim(req.getParameter("rollNo"));
        String email = trim(req.getParameter("email"));
        String password = req.getParameter("password");

        if (name.isEmpty() || email.isEmpty() || password == null || password.isEmpty()) {
            req.setAttribute("error", "Please fill in all required fields.");
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
            return;
        }

        try {
            if (dao.emailExists(email)) {
                req.setAttribute("error", "An account with this email already exists.");
                req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
                return;
            }
            User u = new User();
            u.setName(name);
            u.setRollNo(rollNo);
            u.setEmail(email);
            u.setPassword(password);
            dao.register(u);

            String msg = URLEncoder.encode("Registration successful! Please login.", StandardCharsets.UTF_8);
            resp.sendRedirect(req.getContextPath() + "/login?msg=" + msg);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private static String trim(String v) {
        return v == null ? "" : v.trim();
    }
}
