package model;

import java.sql.Timestamp;

public class Attendance {
    private int       attId;
    private int       lectureId;
    private String    lectureTitle;
    private int       studentId;
    private String    studentName;
    private String    status;
    private Timestamp markedOn;

    public Attendance() {}

    public int       getAttId()                       { return attId; }
    public void      setAttId(int attId)              { this.attId = attId; }
    public int       getLectureId()                   { return lectureId; }
    public void      setLectureId(int lectureId)      { this.lectureId = lectureId; }
    public String    getLectureTitle()                { return lectureTitle; }
    public void      setLectureTitle(String t)        { this.lectureTitle = t; }
    public int       getStudentId()                   { return studentId; }
    public void      setStudentId(int studentId)      { this.studentId = studentId; }
    public String    getStudentName()                 { return studentName; }
    public void      setStudentName(String name)      { this.studentName = name; }
    public String    getStatus()                      { return status; }
    public void      setStatus(String status)         { this.status = status; }
    public Timestamp getMarkedOn()                    { return markedOn; }
    public void      setMarkedOn(Timestamp markedOn)  { this.markedOn = markedOn; }
}
