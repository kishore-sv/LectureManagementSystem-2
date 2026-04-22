package model;

import java.sql.Timestamp;

public class Announcement {
    private int       annId;
    private int       teacherId;
    private String    teacherName;
    private String    title;
    private String    content;
    private Timestamp postedOn;

    public Announcement() {}

    public int       getAnnId()                      { return annId; }
    public void      setAnnId(int annId)             { this.annId = annId; }
    public int       getTeacherId()                  { return teacherId; }
    public void      setTeacherId(int teacherId)     { this.teacherId = teacherId; }
    public String    getTeacherName()                { return teacherName; }
    public void      setTeacherName(String name)     { this.teacherName = name; }
    public String    getTitle()                      { return title; }
    public void      setTitle(String title)          { this.title = title; }
    public String    getContent()                    { return content; }
    public void      setContent(String content)      { this.content = content; }
    public Timestamp getPostedOn()                   { return postedOn; }
    public void      setPostedOn(Timestamp postedOn) { this.postedOn = postedOn; }
}
