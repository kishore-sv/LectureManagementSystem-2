<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Lectures – SLMS</title>
  <link rel="stylesheet" href="../css/style.css">
</head>
<body>
  <%@ include file="navbar.jsp" %>
  <div class="container">
    <div class="page-header">
      <h2>📖 All Lectures</h2>
    </div>

    <div class="table-wrapper">
      <table class="data-table">
        <thead>
          <tr>
            <th>#</th>
            <th>Title</th>
            <th>Subject</th>
            <th>Teacher</th>
            <th>Date</th>
            <th>Time</th>
            <th>Materials</th>
          </tr>
        </thead>
        <tbody>
          <c:choose>
            <c:when test="${empty lectures}">
              <tr><td colspan="7" class="empty-row">No lectures available yet.</td></tr>
            </c:when>
            <c:otherwise>
              <c:forEach items="${lectures}" var="l" varStatus="status">
                <tr>
                  <td>${status.count}</td>
                  <td><strong>${l.title}</strong></td>
                  <td><span class="badge">${l.subject}</span></td>
                  <td>${not empty l.teacherName ? l.teacherName : "—"}</td>
                  <td>${l.lectureDate}</td>
                  <td>${l.lectureTime}</td>
                  <td>
                    <a href="../student/lectures?lectureId=${l.lectureId}"
                       class="btn btn-sm btn-secondary">📁 View Files</a>
                  </td>
                </tr>
              </c:forEach>
            </c:otherwise>
          </c:choose>
        </tbody>
      </table>
    </div>

    <!-- Materials Panel -->
    <c:if test="${not empty selectedLecture}">
    <div class="form-card" style="margin-top:28px;">
      <h4>📁 Materials for: ${selectedLecture.title}</h4>
      <c:choose>
        <c:when test="${empty materials}">
          <p class="empty-state">No files uploaded for this lecture yet.</p>
        </c:when>
        <c:otherwise>
          <c:forEach items="${materials}" var="m">
            <div class="material-row">
              <span>📄 ${m.fileName}</span>
              <a href="../student/lectures?action=download&id=${m.materialId}"
                 class="btn btn-sm btn-primary">⬇ Download</a>
            </div>
          </c:forEach>
        </c:otherwise>
      </c:choose>
    </div>
    </c:if>
  </div>
</body>
</html>
