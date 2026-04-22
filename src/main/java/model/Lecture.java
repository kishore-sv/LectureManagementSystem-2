package model;

import java.sql.Date;
import java.sql.Time;

public class Lecture {
    private int    lectureId;
    private String title;
    private String subject;
    private String description;
    private int    teacherId;
    private String teacherName;
    private Date   lectureDate;
    private Time   lectureTime;

    public Lecture() {}

    public Lecture(int lectureId, String title, String subject,
                   String description, int teacherId,
                   Date lectureDate, Time lectureTime) {
        this.lectureId   = lectureId;
        this.title       = title;
        this.subject     = subject;
        this.description = description;
        this.teacherId   = teacherId;
        this.lectureDate = lectureDate;
        this.lectureTime = lectureTime;
    }

    public int    getLectureId()                    { return lectureId; }
    public void   setLectureId(int id)              { this.lectureId = id; }
    public String getTitle()                        { return title; }
    public void   setTitle(String title)            { this.title = title; }
    public String getSubject()                      { return subject; }
    public void   setSubject(String subject)        { this.subject = subject; }
    public String getDescription()                  { return description; }
    public void   setDescription(String desc)       { this.description = desc; }
    public int    getTeacherId()                    { return teacherId; }
    public void   setTeacherId(int teacherId)       { this.teacherId = teacherId; }
    public String getTeacherName()                  { return teacherName; }
    public void   setTeacherName(String name)       { this.teacherName = name; }
    public Date   getLectureDate()                  { return lectureDate; }
    public void   setLectureDate(Date lectureDate)  { this.lectureDate = lectureDate; }
    public Time   getLectureTime()                  { return lectureTime; }
    public void   setLectureTime(Time lectureTime)  { this.lectureTime = lectureTime; }
}
