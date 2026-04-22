<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Attendance – SLMS</title>
  <link rel="stylesheet" href="../css/style.css">
</head>
<body>
  <%@ include file="navbar.jsp" %>
  <div class="container">
    <div class="page-header">
      <h2>✅ Mark Attendance</h2>
    </div>

    <c:if test="${param.success == '1'}">
      <div class="alert alert-success">✅ Attendance saved successfully!</div>
    </c:if>

    <!-- Lecture Selector -->
    <div class="form-card" style="margin-bottom:24px;">
      <form method="get" action="../teacher/attendance">
        <div class="form-row" style="align-items:flex-end;">
          <div class="form-group" style="flex:1;">
            <label>Select Lecture</label>
            <select name="lectureId" onchange="this.form.submit()">
              <option value="">-- Choose a lecture --</option>
              <c:forEach items="${lectures}" var="l">
                <option value="${l.lectureId}" ${l.lectureId == param.lectureId ? 'selected' : ''}>
                  ${l.title} – ${l.lectureDate}
                </option>
              </c:forEach>
            </select>
          </div>
        </div>
      </form>
    </div>

    <!-- Attendance Form -->
    <c:choose>
      <c:when test="${not empty param.lectureId and not empty students}">
        <div class="form-card">
          <form action="../teacher/attendance" method="post">
            <input type="hidden" name="lectureId" value="${param.lectureId}">
            <div class="table-wrapper">
              <table class="data-table">
                <thead>
                  <tr>
                    <th>#</th>
                    <th>Student Name</th>
                    <th>Email</th>
                    <th style="text-align:center;">Present</th>
                    <th style="text-align:center;">Absent</th>
                  </tr>
                </thead>
                <tbody>
                  <c:forEach items="${students}" var="s" varStatus="status">
                    <c:set var="userStatus" value="${not empty existingAttendance[s.userId] ? existingAttendance[s.userId] : 'Present'}" />
                    <tr>
                      <td>${status.count}</td>
                      <td><strong>${s.name}</strong></td>
                      <td>${s.email}</td>
                      <td style="text-align:center;">
                        <input type="radio" name="status_${s.userId}"
                               value="Present" ${userStatus == 'Present' ? 'checked' : ''}>
                      </td>
                      <td style="text-align:center;">
                        <input type="radio" name="status_${s.userId}"
                               value="Absent" ${userStatus == 'Absent' ? 'checked' : ''}>
                      </td>
                    </tr>
                  </c:forEach>
                </tbody>
              </table>
            </div>
            <div class="form-actions" style="margin-top:16px;">
              <button type="submit" class="btn btn-primary">💾 Save Attendance</button>
            </div>
          </form>
        </div>
      </c:when>
      <c:when test="${empty param.lectureId}">
        <div class="empty-state">Select a lecture above to mark attendance.</div>
      </c:when>
      <c:otherwise>
        <div class="empty-state">No students registered yet.</div>
      </c:otherwise>
    </c:choose>
  </div>
</body>
</html>
