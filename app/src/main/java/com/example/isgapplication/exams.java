package com.example.isgapplication;

public class exams {
    String date, time, subject, classe, type;

    public exams() {
    }

    public exams(String date, String time, String subject, String classe, String type) {
        this.date = date;
        this.time = time;
        this.subject = subject;
        this.classe = classe;
        this.type = type;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}