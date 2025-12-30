package com.example.isgapplication;

public class HelperClass {

    String name, email, password, repassword, type;

    public HelperClass(String name, String email, String password, String repassword, String type) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.repassword = repassword;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRepassword() {
        return repassword;
    }

    public void setRepassword(String repassword) {
        this.repassword = repassword;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public HelperClass() {
    }
}

