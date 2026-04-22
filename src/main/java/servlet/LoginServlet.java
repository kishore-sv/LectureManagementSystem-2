package servlet;

import dao.UserDAO;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        // If already logged in, redirect to dashboard
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("loggedUser") != null) {
            User user = (User) session.getAttribute("loggedUser");
            if ("teacher".equals(user.getRole())) {
                res.sendRedirect(req.getContextPath() + "/teacher/dashboard");
            } else {
                res.sendRedirect(req.getContextPath() + "/student/dashboard");
            }
            return;
        }
        req.getRequestDispatcher("/login.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String email    = req.getParameter("email");
        String password = req.getParameter("password");

        if (email == null || email.trim().isEmpty() ||
            password == null || password.trim().isEmpty()) {
            req.setAttribute("error", "Email and password are required.");
            req.getRequestDispatcher("/login.jsp").forward(req, res);
            return;
        }

        UserDAO dao  = new UserDAO();
        User    user = dao.authenticate(email.trim(), password);

        if (user != null) {
            HttpSession session = req.getSession(true);
            session.setAttribute("loggedUser", user);
            session.setAttribute("role", user.getRole());
            session.setMaxInactiveInterval(30 * 60); // 30 minutes

            if ("teacher".equals(user.getRole())) {
                res.sendRedirect(req.getContextPath() + "/teacher/dashboard");
            } else {
                res.sendRedirect(req.getContextPath() + "/student/dashboard");
            }
        } else {
            req.setAttribute("error", "Invalid email or password. Please try again.");
            req.setAttribute("email", email); // Preserve email field
            req.getRequestDispatcher("/login.jsp").forward(req, res);
        }
    }
}
