<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>My Attendance – SLMS</title>
  <link rel="stylesheet" href="../css/style.css">
</head>
<body>
  <%@ include file="navbar.jsp" %>
  <div class="container">
    <div class="page-header">
      <h2>📊 My Attendance</h2>
    </div>

    <!-- Summary Card -->
    <div class="att-summary ${attendancePct < 75 ? 'att-low' : 'att-good'}">
      <div class="att-summary-pct">${attendancePct}%</div>
      <div class="att-summary-label">Overall Attendance</div>
      <c:choose>
        <c:when test="${attendancePct < 75}">
          <div class="att-warning">⚠ Your attendance is below 75%. Please attend more classes.</div>
        </c:when>
        <c:otherwise>
          <div class="att-ok">✅ Good attendance! Keep it up.</div>
        </c:otherwise>
      </c:choose>
    </div>

    <!-- Attendance Table -->
    <div class="table-wrapper" style="margin-top:24px;">
      <table class="data-table">
        <thead>
          <tr>
            <th>#</th>
            <th>Lecture</th>
            <th>Status</th>
            <th>Marked On</th>
          </tr>
        </thead>
        <tbody>
          <c:choose>
            <c:when test="${empty attendanceList}">
              <tr><td colspan="4" class="empty-row">No attendance records yet.</td></tr>
            </c:when>
            <c:otherwise>
              <c:forEach items="${attendanceList}" var="a" varStatus="status">
                <tr>
                  <td>${status.count}</td>
                  <td>${a.lectureTitle}</td>
                  <td>
                    <span class="status-badge ${a.status == 'Present' ? 'status-present' : 'status-absent'}">
                      <c:out value="${a.status == 'Present' ? '✅ Present' : '❌ Absent'}" />
                    </span>
                  </td>
                  <td>${a.markedOn}</td>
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
