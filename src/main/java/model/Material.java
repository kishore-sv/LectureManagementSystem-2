package model;

import java.sql.Timestamp;

public class Material {
    private int       materialId;
    private int       lectureId;
    private String    lectureTitle;
    private String    fileName;
    private String    filePath;
    private Timestamp uploadedOn;

    public Material() {}

    public int       getMaterialId()                    { return materialId; }
    public void      setMaterialId(int materialId)      { this.materialId = materialId; }
    public int       getLectureId()                     { return lectureId; }
    public void      setLectureId(int lectureId)        { this.lectureId = lectureId; }
    public String    getLectureTitle()                  { return lectureTitle; }
    public void      setLectureTitle(String t)          { this.lectureTitle = t; }
    public String    getFileName()                      { return fileName; }
    public void      setFileName(String fileName)       { this.fileName = fileName; }
    public String    getFilePath()                      { return filePath; }
    public void      setFilePath(String filePath)       { this.filePath = filePath; }
    public Timestamp getUploadedOn()                    { return uploadedOn; }
    public void      setUploadedOn(Timestamp uploadedOn){ this.uploadedOn = uploadedOn; }
}
