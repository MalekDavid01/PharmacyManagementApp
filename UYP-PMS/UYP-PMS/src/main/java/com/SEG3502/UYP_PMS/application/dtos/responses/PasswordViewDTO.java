package com.SEG3502.UYP_PMS.application.dtos.responses;

public class PasswordViewDTO {
    private String password;

    public PasswordViewDTO(String password){
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password){
        this.password = password;
    }
}
