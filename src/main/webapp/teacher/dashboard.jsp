<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Teacher Dashboard – SLMS</title>
  <link rel="stylesheet" href="../css/style.css">
</head>
<body>
  <%@ include file="navbar.jsp" %>

  <div class="container">
    <div class="page-header">
      <h2>Welcome, ${loggedUser.name} 👋</h2>
      <p>Manage your lectures, attendance, materials and announcements.</p>
    </div>

    <!-- Stats Row -->
    <div class="stats-row">
      <div class="stat-card">
        <div class="stat-icon">📖</div>
        <div class="stat-number">${totalLectures}</div>
        <div class="stat-label">Total Lectures</div>
      </div>
      <div class="stat-card">
        <div class="stat-icon">🎓</div>
        <div class="stat-number">${totalStudents}</div>
        <div class="stat-label">Students</div>
      </div>
    </div>

    <!-- Quick Action Cards -->
    <h3 class="section-title">Quick Actions</h3>
    <div class="card-grid">
      <div class="dash-card">
        <div class="dash-card-icon" style="background:#EEF3FF; color:#1A3A8F;">📖</div>
        <h4>Manage Lectures</h4>
        <p>Add, edit or delete your scheduled lectures.</p>
        <a href="../teacher/lectures" class="btn btn-primary">Go to Lectures</a>
      </div>
      <div class="dash-card">
        <div class="dash-card-icon" style="background:#FFF7ED; color:#C2410C;">✅</div>
        <h4>Attendance</h4>
        <p>Mark and review student attendance records.</p>
        <a href="../teacher/attendance" class="btn btn-primary">Mark Attendance</a>
      </div>
      <div class="dash-card">
        <div class="dash-card-icon" style="background:#F0FDF4; color:#15803D;">📁</div>
        <h4>Materials</h4>
        <p>Upload PDF notes and resources for students.</p>
        <a href="../teacher/materials" class="btn btn-primary">Upload Materials</a>
      </div>
      <div class="dash-card">
        <div class="dash-card-icon" style="background:#FDF4FF; color:#7E22CE;">📣</div>
        <h4>Announcements</h4>
        <p>Post updates and notices for all students.</p>
        <a href="../teacher/announcements" class="btn btn-primary">Post Announcement</a>
      </div>
    </div>
  </div>
</body>
</html>
