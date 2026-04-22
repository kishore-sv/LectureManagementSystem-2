package servlet;

import dao.*;
import model.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.File;
import java.nio.file.Files;

@WebServlet("/student/lectures")
public class StudentLectureServlet extends HttpServlet {

    private final LectureDAO  lectureDAO  = new LectureDAO();
    private final MaterialDAO materialDAO = new MaterialDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String action = req.getParameter("action");

        // File download for students
        if ("download".equals(action)) {
            int materialId = Integer.parseInt(req.getParameter("id"));
            Material m = materialDAO.getMaterialById(materialId);
            if (m != null) {
                File file = new File(m.getFilePath());
                if (file.exists()) {
                    res.setContentType("application/octet-stream");
                    res.setHeader("Content-Disposition",
                            "attachment; filename=\"" + m.getFileName() + "\"");
                    Files.copy(file.toPath(), res.getOutputStream());
                    return;
                }
            }
            res.sendRedirect(req.getContextPath() + "/student/lectures?error=notfound");
            return;
        }

        // View materials for a specific lecture
        String lectureIdStr = req.getParameter("lectureId");
        if (lectureIdStr != null) {
            int lectureId = Integer.parseInt(lectureIdStr);
            req.setAttribute("selectedLecture", lectureDAO.getLectureById(lectureId));
            req.setAttribute("materials", materialDAO.getMaterialsByLecture(lectureId));
        }

        req.setAttribute("lectures", lectureDAO.getAllLectures());
        req.getRequestDispatcher("/student/lectures.jsp").forward(req, res);
    }
}
