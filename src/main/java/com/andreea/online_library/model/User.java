package com.andreea.online_library.model;

public class User {
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String createdAt;

    public User(String email, String password, String firstName, String lastName, String createdAt) {
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.createdAt = createdAt;
    }
}
