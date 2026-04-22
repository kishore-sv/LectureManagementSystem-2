package servlet;

import dao.AttendanceDAO;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/student/dashboard")
public class StudentDashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        User student = (User) session.getAttribute("loggedUser");
        if (!"student".equals(student.getRole())) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        AttendanceDAO dao = new AttendanceDAO();
        double pct = dao.getAttendancePercentage(student.getUserId());
        req.setAttribute("attendancePct", String.format("%.1f", pct));

        req.getRequestDispatcher("/student/dashboard.jsp").forward(req, res);
    }
}
