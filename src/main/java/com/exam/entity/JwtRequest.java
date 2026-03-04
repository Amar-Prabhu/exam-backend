package com.exam.entity;

public class JwtRequest {

    String username;
    String password;

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public JwtRequest(String password) {
        this.password = password;
        this.username = username;
    }

    public JwtRequest() {
    }
}
