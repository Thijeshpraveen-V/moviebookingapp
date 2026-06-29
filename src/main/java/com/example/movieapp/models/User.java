package com.example.movieapp.models;

public class User {
    private String username;
    private String password;
    private String emailOrPhone;

    public User() {}

    public User(String username, String password, String emailOrPhone) {
        this.username = username;
        this.password = password;
        this.emailOrPhone = emailOrPhone;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmailOrPhone() {
        return emailOrPhone;
    }

    public void setEmailOrPhone(String emailOrPhone) {
        this.emailOrPhone = emailOrPhone;
    }
}
