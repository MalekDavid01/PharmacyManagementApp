package com.SEG3502.UYP_PMS.adapters.services.implementation.application;

import com.SEG3502.UYP_PMS.application.services.GeneratePasswordService;
import org.springframework.stereotype.Component;
import org.apache.commons.lang3.RandomStringUtils;

@Component
public class GeneratePasswordServiceAdapter implements GeneratePasswordService {
    @Override
    public String generatePassword(){
        String password = RandomStringUtils.random(12, true, true);
        return password;
    }
}
