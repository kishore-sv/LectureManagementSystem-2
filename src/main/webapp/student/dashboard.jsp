<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Student Dashboard – SLMS</title>
  <link rel="stylesheet" href="../css/style.css">
</head>
<body>
  <%@ include file="navbar.jsp" %>
  <div class="container">
    <div class="page-header">
      <h2>Welcome, ${loggedUser.name} 🎓</h2>
      <p>View your lectures, attendance and announcements.</p>
    </div>

    <!-- Stats Row -->
    <div class="stats-row">
      <div class="stat-card ${not empty attendancePct and attendancePct < 75 ? 'stat-danger' : 'stat-success'}">
        <div class="stat-icon">📊</div>
        <div class="stat-number">${not empty attendancePct ? attendancePct : '0.0'}%</div>
        <div class="stat-label">Attendance</div>
      </div>
    </div>

    <!-- Cards -->
    <h3 class="section-title">Quick Links</h3>
    <div class="card-grid">
      <div class="dash-card">
        <div class="dash-card-icon" style="background:#EEF3FF; color:#1A3A8F;">📖</div>
        <h4>My Lectures</h4>
        <p>View scheduled lectures and download study materials.</p>
        <a href="../student/lectures" class="btn btn-primary">View Lectures</a>
      </div>
      <div class="dash-card">
        <div class="dash-card-icon" style="background:#F0FDF4; color:#15803D;">📊</div>
        <h4>My Attendance</h4>
        <p>Check your attendance record for all lectures.</p>
        <a href="../student/attendance" class="btn btn-primary">View Attendance</a>
      </div>
      <div class="dash-card">
        <div class="dash-card-icon" style="background:#FDF4FF; color:#7E22CE;">📣</div>
        <h4>Announcements</h4>
        <p>Read the latest teacher announcements and notices.</p>
        <a href="../student/announcements" class="btn btn-primary">View All</a>
      </div>
    </div>
  </div>
</body>
</html>
