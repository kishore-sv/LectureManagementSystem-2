package servlet;

import dao.AnnouncementDAO;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/teacher/announcements")
public class AnnouncementServlet extends HttpServlet {

    private final AnnouncementDAO dao = new AnnouncementDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String action = req.getParameter("action");
        if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.deleteAnnouncement(id);
            res.sendRedirect(req.getContextPath() + "/teacher/announcements?msg=deleted");
            return;
        }

        req.setAttribute("announcements", dao.getAllAnnouncements());
        req.getRequestDispatcher("/teacher/announcements.jsp").forward(req, res);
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

        String title   = req.getParameter("title").trim();
        String content = req.getParameter("content").trim();

        if (!title.isEmpty() && !content.isEmpty()) {
            dao.addAnnouncement(teacher.getUserId(), title, content);
        }
        res.sendRedirect(req.getContextPath() + "/teacher/announcements?msg=posted");
    }
}
