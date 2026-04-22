<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.*,java.util.*" %>
<%
    User teacher = (User) session.getAttribute("loggedUser");
    if (teacher == null || !"teacher".equals(teacher.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login"); return;
    }
    List<Announcement> announcements = (List<Announcement>) request.getAttribute("announcements");
    String msg = request.getParameter("msg");
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Announcements – SLMS</title>
  <link rel="stylesheet" href="../css/style.css">
</head>
<body>
  <%@ include file="navbar.jsp" %>
  <div class="container">
    <div class="page-header">
      <h2>📣 Announcements</h2>
    </div>

    <% if ("posted".equals(msg)) { %>
      <div class="alert alert-success">✅ Announcement posted successfully!</div>
    <% } else if ("deleted".equals(msg)) { %>
      <div class="alert alert-warning">🗑 Announcement deleted.</div>
    <% } %>

    <!-- Post Form -->
    <div class="form-card" style="margin-bottom:28px;">
      <h4 style="margin-bottom:16px;">Post New Announcement</h4>
      <form action="../teacher/announcements" method="post">
        <div class="form-group">
          <label>Title *</label>
          <input type="text" name="title" required maxlength="200"
                 placeholder="Announcement headline" />
        </div>
        <div class="form-group">
          <label>Content *</label>
          <textarea name="content" rows="4" required
                    placeholder="Write your announcement here..."></textarea>
        </div>
        <div class="form-actions">
          <button type="submit" class="btn btn-primary">📣 Post Announcement</button>
        </div>
      </form>
    </div>

    <!-- Announcements List -->
    <h4 style="margin-bottom:12px;">Posted Announcements</h4>
    <% if (announcements == null || announcements.isEmpty()) { %>
      <div class="empty-state">No announcements posted yet.</div>
    <% } else {
         for (Announcement a : announcements) { %>
      <div class="ann-card">
        <div class="ann-header">
          <div>
            <h4 class="ann-title">📢 <%= a.getTitle() %></h4>
            <span class="ann-meta">By <%= a.getTeacherName() %> &nbsp;|&nbsp; <%= a.getPostedOn() %></span>
          </div>
          <a href="../teacher/announcements?action=delete&id=<%= a.getAnnId() %>"
             class="btn btn-sm btn-danger"
             onclick="return confirm('Delete this announcement?')">🗑</a>
        </div>
        <p class="ann-content"><%= a.getContent() %></p>
      </div>
    <% } } %>
  </div>
</body>
</html>
