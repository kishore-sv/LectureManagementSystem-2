package servlet;

import dao.AttendanceDAO;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/student/attendance")
public class StudentAttendanceServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        User student = (User) session.getAttribute("loggedUser");

        AttendanceDAO dao = new AttendanceDAO();
        req.setAttribute("attendanceList", dao.getAttendanceByStudent(student.getUserId()));
        req.setAttribute("attendancePct",
                String.format("%.1f", dao.getAttendancePercentage(student.getUserId())));

        req.getRequestDispatcher("/student/attendance.jsp").forward(req, res);
    }
}
