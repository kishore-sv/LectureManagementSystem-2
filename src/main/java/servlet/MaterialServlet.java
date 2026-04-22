package servlet;

import dao.MaterialDAO;
import dao.LectureDAO;
import model.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.nio.file.*;

@WebServlet("/teacher/materials")
@MultipartConfig(maxFileSize = 10 * 1024 * 1024) // 10 MB max
public class MaterialServlet extends HttpServlet {

    private final MaterialDAO materialDAO = new MaterialDAO();
    private final LectureDAO  lectureDAO  = new LectureDAO();

    private String getUploadDir() {
        return getServletContext().getRealPath("") + File.separator + "uploads";
    }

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

        // Handle file download
        if ("download".equals(action)) {
            int    materialId = Integer.parseInt(req.getParameter("id"));
            Material m = materialDAO.getMaterialById(materialId);
            if (m != null) {
                File file = new File(m.getFilePath());
                if (file.exists()) {
                    res.setContentType("application/octet-stream");
                    res.setHeader("Content-Disposition", "attachment; filename=\"" + m.getFileName() + "\"");
                    Files.copy(file.toPath(), res.getOutputStream());
                    return;
                }
            }
            res.sendRedirect(req.getContextPath() + "/teacher/materials?error=notfound");
            return;
        }

        // Handle delete
        if ("delete".equals(action)) {
            int materialId = Integer.parseInt(req.getParameter("id"));
            Material m = materialDAO.getMaterialById(materialId);
            if (m != null) {
                new File(m.getFilePath()).delete(); // Delete physical file
                materialDAO.deleteMaterial(materialId);
            }
            res.sendRedirect(req.getContextPath() + "/teacher/materials?msg=deleted");
            return;
        }

        req.setAttribute("lectures", lectureDAO.getLecturesByTeacher(teacher.getUserId()));
        req.setAttribute("materials", materialDAO.getAllMaterials());
        req.getRequestDispatcher("/teacher/materials.jsp").forward(req, res);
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

        // Create upload directory if it doesn't exist
        String uploadDir = getUploadDir();
        Files.createDirectories(Paths.get(uploadDir));

        Part filePart = req.getPart("materialFile");
        String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
        if (fileName.isEmpty()) {
            res.sendRedirect(req.getContextPath() + "/teacher/materials?error=nofile");
            return;
        }

        // Save file with timestamp to avoid conflicts
        String savedName = System.currentTimeMillis() + "_" + fileName;
        String filePath  = uploadDir + File.separator + savedName;
        filePart.write(filePath);

        materialDAO.addMaterial(lectureId, fileName, filePath);
        res.sendRedirect(req.getContextPath() + "/teacher/materials?msg=uploaded");
    }
}
