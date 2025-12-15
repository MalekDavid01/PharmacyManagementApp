package com.SEG3502.UYP_PMS.application.dtos.responses;

import java.util.Date;

public class DrugReportViewDTO {
    public long DIN;
    public Date startDate;
    public Date endDate;
    public int numberPrescription;
    public int totalQuantityPrescribed;

    public long getDIN() {
        return DIN;
    }

    public void setDIN(long DIN) {
        this.DIN = DIN;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public int getNumberPrescription() {
        return numberPrescription;
    }

    public void setNumberPrescription(int numberPrescription) {
        this.numberPrescription = numberPrescription;
    }

    public int getTotalQuantityPrescribed() {
        return totalQuantityPrescribed;
    }

    public void setTotalQuantityPrescribed(int totalQuantityPrescribed) {
        this.totalQuantityPrescribed = totalQuantityPrescribed;
    }
}
