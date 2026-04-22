<nav class="navbar">
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
  <a class="nav-brand" href="#">📚 SLMS</a>
  <div class="nav-links">
    <c:if test="${loggedUser.role == 'teacher'}">
      <a href="../teacher/dashboard">Dashboard</a>
      <a href="../teacher/lectures">Lectures</a>
      <a href="../teacher/attendance">Attendance</a>
      <a href="../teacher/materials">Materials</a>
      <a href="../teacher/announcements">Announcements</a>
    </c:if>
  </div>
  <div class="nav-user">
    <span>👤 ${loggedUser.name}</span>
    <a href="../logout" class="btn btn-outline-light btn-sm">Logout</a>
  </div>
</nav>
