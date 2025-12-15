package com.SEG3502.UYP_PMS.application.dtos.responses;

public class JwtViewDTO {
    private String token;
    private String role;
    private boolean changePassword;

    public JwtViewDTO(String token, String role, boolean changePassword) {
        this.token = token;
        this.role = role;
        this.changePassword = changePassword;
    }

    public String getToken() {
        return token;
    }

    public String getRole(){
        return role;
    }

    public boolean isChangePassword(){
        return changePassword;
    }

    public void setToken(String token){
        this.token = token;
    }

    public void setRole(String role){
        this.role = role;
    }

    public void setChangePassword(boolean changePassword){
        this.changePassword = changePassword;
    }
}
