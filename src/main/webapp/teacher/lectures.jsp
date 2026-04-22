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
      <h2>📖 Manage Lectures</h2>
      <a href="../teacher/lectures?action=add" class="btn btn-primary">+ Add New Lecture</a>
    </div>

    <c:choose>
      <c:when test="${param.msg == 'added'}">
        <div class="alert alert-success">✅ Lecture added successfully!</div>
      </c:when>
      <c:when test="${param.msg == 'updated'}">
        <div class="alert alert-success">✅ Lecture updated successfully!</div>
      </c:when>
      <c:when test="${param.msg == 'deleted'}">
        <div class="alert alert-warning">🗑 Lecture deleted.</div>
      </c:when>
    </c:choose>

    <div class="table-wrapper">
      <table class="data-table">
        <thead>
          <tr>
            <th>#</th>
            <th>Title</th>
            <th>Subject</th>
            <th>Date</th>
            <th>Time</th>
            <th>Description</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <c:choose>
            <c:when test="${empty lectures}">
              <tr><td colspan="7" class="empty-row">No lectures yet. Add your first lecture!</td></tr>
            </c:when>
            <c:otherwise>
              <c:forEach items="${lectures}" var="l" varStatus="status">
                <tr>
                  <td>${status.count}</td>
                  <td><strong>${l.title}</strong></td>
                  <td><span class="badge">${l.subject}</span></td>
                  <td>${l.lectureDate}</td>
                  <td>${l.lectureTime}</td>
                  <td class="desc-cell">${not empty l.description ? l.description : "—"}</td>
                  <td class="action-cell">
                    <a href="../teacher/lectures?action=edit&id=${l.lectureId}"
                       class="btn btn-sm btn-secondary">✏ Edit</a>
                    <a href="../teacher/lectures?action=delete&id=${l.lectureId}"
                       class="btn btn-sm btn-danger"
                       onclick="return confirm('Delete this lecture and all its records?')">🗑 Delete</a>
                  </td>
                </tr>
              </c:forEach>
            </c:otherwise>
          </c:choose>
        </tbody>
      </table>
    </div>
  </div>
</body>
</html>
