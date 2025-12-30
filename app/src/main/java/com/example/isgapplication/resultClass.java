package com.example.isgapplication;

public class resultClass {
    String subject,studentName , result , level,type;

    public resultClass() {
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public resultClass(String subject, String studentName, String result, String level, String type) {
        this.subject = subject;
        this.studentName = studentName;
        this.result = result;
        this.level = level;
        this.type = type;
    }

}
