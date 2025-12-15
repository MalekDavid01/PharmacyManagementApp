package com.SEG3502.UYP_PMS.application.dtos.queries;

import java.util.Date;

public class FillInfoDTO {
    private Integer lotNumber;
    private Date expiryDate;

    public FillInfoDTO(Integer lotNumber, Date expiryDate){
        this.lotNumber = lotNumber;
        this.expiryDate = expiryDate;
    }

    public int getLotNumber() {
        return lotNumber;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }
}
