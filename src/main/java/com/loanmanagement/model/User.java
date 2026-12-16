package com.loanmanagement.model;

public class User {

    private int userId;
    private String userName;
    private String passwordHash;
    private String role;
    private String createdAt;

    public User(int userId, String userName,
                String passwordHash, String role,
                String createdAt) {

        this.userId = userId;
        this.userName = userName;
        this.passwordHash = passwordHash;
        this.role = role;
        this.createdAt = createdAt;
    }

    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getRole() {
        return role;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
