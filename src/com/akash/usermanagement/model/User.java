package com.akash.usermanagement.model;
import java.time.LocalDateTime;
public class User {
    private String id;
    private String name;
    private String email;
    private String password;
    private Role role;
    private LocalDateTime createdAt;

    //in getters,we didn't use this.role or this.name because its obvious here we can use this also but its unnecessary
    // this is used when we dont know which filed is which like in constructor we dont know left side name is field
    //and right side is parameter so we write this in the left side
    public Role getRole() {
        return role;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getId() {
        return id;
    }

    public User(String id, String name, String email, String password, Role role){
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.createdAt = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", role=" + role +
                ", createdAt=" + createdAt +
                '}';
    }
}
