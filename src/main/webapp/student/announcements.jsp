<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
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

    <c:choose>
      <c:when test="${empty announcements}">
        <div class="empty-state">No announcements yet. Check back later!</div>
      </c:when>
      <c:otherwise>
        <c:forEach items="${announcements}" var="a">
          <div class="ann-card">
            <div class="ann-header">
              <div>
                <h4 class="ann-title">📢 ${a.title}</h4>
                <span class="ann-meta">By ${a.teacherName} &nbsp;|&nbsp; ${a.postedOn}</span>
              </div>
            </div>
            <p class="ann-content">${a.content}</p>
          </div>
        </c:forEach>
      </c:otherwise>
    </c:choose>
  </div>
</body>
</html>
