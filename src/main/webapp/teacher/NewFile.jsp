<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>${not empty lecture ? 'Edit' : 'Add'} Lecture – SLMS</title>
  <link rel="stylesheet" href="../css/style.css">
</head>
<body>
  <%@ include file="navbar.jsp" %>
  <div class="container">
    <div class="page-header">
      <h2>${not empty lecture ? "✏ Edit Lecture" : "➕ Add New Lecture"}</h2>
      <a href="../teacher/lectures" class="btn btn-secondary">← Back to Lectures</a>
    </div>

    <div class="form-card">
      <form action="../teacher/lectures" method="post">
        <c:if test="${not empty lecture}">
          <input type="hidden" name="lectureId" value="${lecture.lectureId}">
        </c:if>

        <div class="form-row">
          <div class="form-group">
            <label>Lecture Title *</label>
            <input type="text" name="title" required maxlength="200"
                   value="${lecture.title}"
                   placeholder="e.g. Introduction to Java Servlets" />
          </div>
          <div class="form-group">
            <label>Subject *</label>
            <input type="text" name="subject" required maxlength="100"
                   value="${lecture.subject}"
                   placeholder="e.g. Java EE" />
          </div>
        </div>

        <div class="form-row">
          <div class="form-group">
            <label>Date *</label>
            <input type="date" name="lectureDate" required
                   value="${lecture.lectureDate}" />
          </div>
          <div class="form-group">
            <label>Time *</label>
            <input type="time" name="lectureTime" required
                   value="${lecture.lectureTime}" />
          </div>
        </div>

        <div class="form-group">
          <label>Description</label>
          <textarea name="description" rows="4"
                    placeholder="Brief description of this lecture's topics...">${lecture.description}</textarea>
        </div>

        <div class="form-actions">
          <button type="submit" class="btn btn-primary">
            ${not empty lecture ? "💾 Update Lecture" : "➕ Add Lecture"}
          </button>
          <a href="../teacher/lectures" class="btn btn-secondary">Cancel</a>
        </div>
      </form>
    </div>
  </div>
</body>
</html>
