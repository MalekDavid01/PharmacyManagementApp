package com.SEG3502.UYP_PMS.infrastructure.jpa.entities.userManagement;

import jakarta.persistence.*;

@Entity
@Table(name = "agents")
public class AgentJpaEntity {

    @Id
    @Column(name = "user_name", nullable = false, unique = true)
    private String userName;   // same identity as domain

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "password", nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private UserRoleJpa role;

    // Only meaningful for Agent / Pharmacist; for Admin we can keep it true
    @Column(name = "is_active", nullable = false)
    private boolean isActive;

    @Column(name = "must_change_password", nullable = false)
    private boolean mustChangePassword;

    public AgentJpaEntity() {
        // for JPA
    }

    public AgentJpaEntity(
            String userName,
            String firstName,
            String lastName,
            String email,
            String password,
            UserRoleJpa role,
            boolean isActive,
            boolean mustChangePassword
    ) {
        this.userName = userName;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.role = role;
        this.isActive = isActive;
        this.mustChangePassword = mustChangePassword;
    }

    // --- getters/setters ---

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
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

    public UserRoleJpa getRole() {
        return role;
    }

    public void setRole(UserRoleJpa role) {
        this.role = role;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public boolean mustChangePassword(){
        return this.mustChangePassword;
    }

    public void setMustChangePassword(boolean mustChangePassword){
        this.mustChangePassword = mustChangePassword;
    }
}
