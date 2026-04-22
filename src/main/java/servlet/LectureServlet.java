package servlet;

import dao.LectureDAO;
import model.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Date;
import java.sql.Time;

@WebServlet("/teacher/lectures")
public class LectureServlet extends HttpServlet {

    private final LectureDAO dao = new LectureDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        User teacher = (User) session.getAttribute("loggedUser");

        String action = req.getParameter("action");

        if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.deleteLecture(id);
            res.sendRedirect(req.getContextPath() + "/teacher/lectures?msg=deleted");
            return;
        }

        if ("edit".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            req.setAttribute("lecture", dao.getLectureById(id));
            req.getRequestDispatcher("/teacher/addLecture.jsp").forward(req, res);
            return;
        }

        if ("add".equals(action)) {
            req.getRequestDispatcher("/teacher/addLecture.jsp").forward(req, res);
            return;
        }

        req.setAttribute("lectures", dao.getLecturesByTeacher(teacher.getUserId()));
        req.getRequestDispatcher("/teacher/lectures.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        User teacher = (User) session.getAttribute("loggedUser");

        String idStr = req.getParameter("lectureId");
        Lecture l = new Lecture();
        l.setTitle(req.getParameter("title").trim());
        l.setSubject(req.getParameter("subject").trim());
        l.setDescription(req.getParameter("description").trim());
        l.setTeacherId(teacher.getUserId());
        l.setLectureDate(Date.valueOf(req.getParameter("lectureDate")));
        l.setLectureTime(Time.valueOf(req.getParameter("lectureTime") + ":00"));

        if (idStr != null && !idStr.isEmpty()) {
            l.setLectureId(Integer.parseInt(idStr));
            dao.updateLecture(l);
            res.sendRedirect(req.getContextPath() + "/teacher/lectures?msg=updated");
        } else {
            dao.addLecture(l);
            res.sendRedirect(req.getContextPath() + "/teacher/lectures?msg=added");
        }
    }
}
