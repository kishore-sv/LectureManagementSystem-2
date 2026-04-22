package servlet;

import dao.*;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/teacher/dashboard")
public class TeacherDashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        User teacher = (User) session.getAttribute("loggedUser");
        if (!"teacher".equals(teacher.getRole())) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        LectureDAO lectureDAO = new LectureDAO();
        UserDAO    userDAO    = new UserDAO();

        req.setAttribute("totalLectures", lectureDAO.getLecturesByTeacher(teacher.getUserId()).size());
        req.setAttribute("totalStudents", userDAO.getAllStudents().size());

        req.getRequestDispatcher("/teacher/dashboard.jsp").forward(req, res);
    }
}
