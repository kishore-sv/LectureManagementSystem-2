package servlet;

import dao.*;
import model.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet("/teacher/attendance")
public class AttendanceServlet extends HttpServlet {

    private final LectureDAO    lectureDAO    = new LectureDAO();
    private final UserDAO       userDAO       = new UserDAO();
    private final AttendanceDAO attendanceDAO = new AttendanceDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        User teacher = (User) session.getAttribute("loggedUser");

        List<Lecture> lectures = lectureDAO.getLecturesByTeacher(teacher.getUserId());
        List<User>    students = userDAO.getAllStudents();

        // If a lecture is selected, load existing attendance for it
        String lectureIdStr = req.getParameter("lectureId");
        if (lectureIdStr != null && !lectureIdStr.isEmpty()) {
            int lectureId = Integer.parseInt(lectureIdStr);
            List<Attendance> existing = attendanceDAO.getAttendanceByLecture(lectureId);
            Map<Integer, String> existingMap = new HashMap<>();
            for (Attendance a : existing) {
                existingMap.put(a.getStudentId(), a.getStatus());
            }
            req.setAttribute("selectedLectureId", lectureId);
            req.setAttribute("existingAttendance", existingMap);
        }

        req.setAttribute("lectures", lectures);
        req.setAttribute("students", students);
        req.getRequestDispatcher("/teacher/attendance.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        int lectureId = Integer.parseInt(req.getParameter("lectureId"));
        List<User> students = userDAO.getAllStudents();

        Map<Integer, String> attendanceMap = new HashMap<>();
        for (User s : students) {
            String status = req.getParameter("status_" + s.getUserId());
            attendanceMap.put(s.getUserId(), (status != null) ? status : "Absent");
        }

        attendanceDAO.markAttendance(lectureId, attendanceMap);
        res.sendRedirect(req.getContextPath() + "/teacher/attendance?success=1&lectureId=" + lectureId);
    }
}
