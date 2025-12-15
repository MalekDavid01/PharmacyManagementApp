package com.SEG3502.UYP_PMS.domain.patientManagement.entities;

public class Address {
    private String street;
    private int streetNumber;
    private Integer unit;
    private String city;
    private String postalCode;

    public Address(
        String street,
        int streetNumber,
        Integer unit,
        String city,
        String postalCode) {
            this.street = street;
            this.streetNumber = streetNumber;
            this.unit = unit;
            this.city = city;
            this.postalCode = postalCode;
    }

    public String getStreet() {
        return street;
    }

    public int getStreetNumber() {
        return streetNumber;
    }

    public Integer getUnit() {
        return unit;
    }

    public String getCity() {
        return city;
    }

    public String getPostalCode() {
        return postalCode;
    }
}
