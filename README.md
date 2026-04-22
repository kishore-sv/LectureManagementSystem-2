# Student Lecture Management System (SLMS)

A comprehensive web-based platform designed to streamline the management of academic lectures, attendance tracking, study materials, and teacher-student communication. Built using **Jakarta EE (Servlets & JSP)** and follows the **MVC (Model-View-Controller)** architecture.

---

## 🚀 Features

### For Teachers
*   **Lecture Management**: Create, edit, and delete scheduled lectures.
*   **Attendance Tracking**: Mark and manage student attendance for specific lectures.
*   **Study Materials**: Upload and manage study materials (PDFs, PPTs, etc.) for each lecture.
*   **Announcements**: Post important updates and notices for students.
*   **Dashboard**: Overview of activities and quick statistics.

### For Students
*   **View Lectures**: Browse all scheduled lectures and view details.
*   **Download Materials**: Access and download files uploaded by teachers.
*   **Attendance Record**: Monitor personal attendance percentage and history.
*   **Announcements**: Stay updated with the latest news from teachers.
*   **Dashboard**: Personalized view of academic status.

---

## 🛠 Tech Stack

*   **Backend**: Java (Jakarta EE 10), Servlets
*   **Frontend**: JSP, JSTL, CSS3, HTML5
*   **Database**: MySQL 8.0+
*   **Build Tool**: Maven
*   **Namespace**: `jakarta.*` (Migration from `javax.*` completed)

---

## 📊 Database Schema (`slms_db`)

The system uses a relational database with the following structure:

### 1. `users`
Stores credentials and roles for both teachers and students.
| Field | Type | Extra |
| :--- | :--- | :--- |
| `user_id` | `int` | Primary Key, Auto Increment |
| `name` | `varchar(100)` | |
| `email` | `varchar(100)` | Unique |
| `password` | `varchar(255)` | |
| `role` | `enum('teacher','student')` | |

### 2. `lectures`
Stores lecture details and schedules.
| Field | Type | Extra |
| :--- | :--- | :--- |
| `lecture_id` | `int` | Primary Key, Auto Increment |
| `title` | `varchar(200)` | |
| `subject` | `varchar(100)` | |
| `description` | `text` | |
| `teacher_id` | `int` | Foreign Key (users) |
| `lecture_date` | `date` | |
| `lecture_time` | `time` | |

### 3. `attendance`
Tracks attendance status for students per lecture.
| Field | Type | Extra |
| :--- | :--- | :--- |
| `att_id` | `int` | Primary Key, Auto Increment |
| `lecture_id` | `int` | Foreign Key (lectures) |
| `student_id` | `int` | Foreign Key (users) |
| `status` | `enum('Present','Absent')` | Default: 'Absent' |

### 4. `materials`
Stores file paths for lecture-related documents.
| Field | Type | Extra |
| :--- | :--- | :--- |
| `material_id` | `int` | Primary Key, Auto Increment |
| `lecture_id` | `int` | Foreign Key (lectures) |
| `file_name` | `varchar(255)` | |
| `file_path` | `varchar(500)` | |

### 5. `announcements`
Teacher-posted notifications.
| Field | Type | Extra |
| :--- | :--- | :--- |
| `ann_id` | `int` | Primary Key, Auto Increment |
| `teacher_id` | `int` | Foreign Key (users) |
| `title` | `varchar(200)` | |
| `content` | `text` | |

---

## 🛠 Setup & Installation

1.  **Clone the Repository**:
    ```bash
    git clone https://github.com/kishore-sv/LectureManagementSystem.git
    ```
2.  **Database Setup**:
    *   Create a database named `slms_db`.
    *   Execute the `database.sql` file provided in the root directory:
        ```bash
        mysql -u your_username -p slms_db < database.sql
        ```
    *   Update `src/main/java/db/DBConnection.java` with your MySQL credentials.
3.  **Build with Maven**:
    ```bash
    mvn clean package
    ```
4.  **Deploy**:
    *   Copy the generated `target/LectureManagementSystem.war` to your Servlet Container's webapps folder (e.g., Apache Tomcat 10+).

---

## 📁 Project Structure

```text
LectureManagementSystem/
├── src/main/java/
│   ├── dao/         # Data Access Objects (DB logic)
│   ├── db/          # Database connection configuration
│   ├── model/       # POJO classes (User, Lecture, etc.)
│   └── servlet/     # Controllers (HTTP request handling)
├── src/main/webapp/
│   ├── css/         # Styling files
│   ├── student/     # Student-facing JSP pages
│   ├── teacher/     # Teacher-facing JSP pages
│   └── WEB-INF/     # web.xml and configurations
├── pom.xml          # Maven configuration
└── README.md        # Project documentation
```
