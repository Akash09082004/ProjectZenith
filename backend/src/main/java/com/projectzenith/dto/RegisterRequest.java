package com.projectzenith.dto;

public class RegisterRequest {
    private String fullName;
    private String email;
    private String password;
    private Integer age;
    private String sport;
    private String role;     // Ye hona zaruri hai
    private String position;
    private String gender;

    // Getters and Setters (Manually added if Lombok not working)
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    
    public String getSport() { return sport; }
    public void setSport(String sport) { this.sport = sport; }
    
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
}