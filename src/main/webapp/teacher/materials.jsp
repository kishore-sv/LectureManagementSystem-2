<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Materials – SLMS</title>
  <link rel="stylesheet" href="../css/style.css">
</head>
<body>
  <%@ include file="navbar.jsp" %>
  <div class="container">
    <div class="page-header">
      <h2>📁 Study Materials</h2>
    </div>

    <c:choose>
      <c:when test="${param.msg == 'uploaded'}">
        <div class="alert alert-success">✅ Material uploaded successfully!</div>
      </c:when>
      <c:when test="${param.msg == 'deleted'}">
        <div class="alert alert-warning">🗑 Material deleted.</div>
      </c:when>
    </c:choose>
    
    <c:if test="${param.error == 'nofile'}">
      <div class="alert alert-error">❌ Please select a file to upload.</div>
    </c:if>

    <!-- Upload Form -->
    <div class="form-card" style="margin-bottom:28px;">
      <h4 style="margin-bottom:16px;">Upload New Material</h4>
      <form action="../teacher/materials" method="post" enctype="multipart/form-data">
        <div class="form-row">
          <div class="form-group" style="flex:1;">
            <label>Select Lecture</label>
            <select name="lectureId" required>
              <option value="">-- Choose lecture --</option>
              <c:forEach items="${lectures}" var="l">
                <option value="${l.lectureId}">
                  ${l.title} (${l.lectureDate})
                </option>
              </c:forEach>
            </select>
          </div>
          <div class="form-group" style="flex:2;">
            <label>Choose File (PDF / DOC / PPT)</label>
            <input type="file" name="materialFile"
                   accept=".pdf,.doc,.docx,.ppt,.pptx,.txt" required />
          </div>
        </div>
        <div class="form-actions">
          <button type="submit" class="btn btn-primary">⬆ Upload Material</button>
        </div>
      </form>
    </div>

    <!-- Materials Table -->
    <div class="table-wrapper">
      <table class="data-table">
        <thead>
          <tr>
            <th>#</th>
            <th>File Name</th>
            <th>Lecture</th>
            <th>Uploaded On</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <c:choose>
            <c:when test="${empty materials}">
              <tr><td colspan="5" class="empty-row">No materials uploaded yet.</td></tr>
            </c:when>
            <c:otherwise>
              <c:forEach items="${materials}" var="m" varStatus="status">
                <tr>
                  <td>${status.count}</td>
                  <td>📄 <strong>${m.fileName}</strong></td>
                  <td>${not empty m.lectureTitle ? m.lectureTitle : "—"}</td>
                  <td>${m.uploadedOn}</td>
                  <td class="action-cell">
                    <a href="../teacher/materials?action=download&id=${m.materialId}"
                       class="btn btn-sm btn-secondary">⬇ Download</a>
                    <a href="../teacher/materials?action=delete&id=${m.materialId}"
                       class="btn btn-sm btn-danger"
                       onclick="return confirm('Delete this file?')">🗑 Delete</a>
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
