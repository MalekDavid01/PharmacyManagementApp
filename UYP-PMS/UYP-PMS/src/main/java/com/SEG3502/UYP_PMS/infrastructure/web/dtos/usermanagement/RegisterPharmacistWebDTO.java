package com.SEG3502.UYP_PMS.infrastructure.web.dtos.usermanagement;

import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;

public class RegisterPharmacistWebDTO {
    private String username;
    private String firstname;
    private String lastname;
    private String email;

    RegisterPharmacistWebDTO(final String username, final String firstname, final String lastname, final String email) {
        this.username = username;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}