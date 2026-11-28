package com.campus.filter;

import com.campus.model.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebFilter({"/dashboard", "/book", "/myBookings", "/cancel", "/admin"})
public class AuthFilter implements Filter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest r = (HttpServletRequest) req;
        HttpServletResponse s = (HttpServletResponse) res;
        HttpSession session = r.getSession(false);
        User u = (session == null) ? null : (User) session.getAttribute("user");

        if (u == null) {
            s.sendRedirect(r.getContextPath() + "/login");
            return;
        }
        if (r.getServletPath().equals("/admin") && !"ADMIN".equals(u.getRole())) {
            s.sendRedirect(r.getContextPath() + "/dashboard");
            return;
        }
        chain.doFilter(req, res);
    }
}
