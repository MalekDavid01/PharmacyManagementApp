package com.SEG3502.UYP_PMS.infrastructure.security;

import org.springframework.security.core.userdetails.UserDetails;

public interface UserDetailsExtended extends UserDetails {
    public boolean isMustChangePassword();
}
