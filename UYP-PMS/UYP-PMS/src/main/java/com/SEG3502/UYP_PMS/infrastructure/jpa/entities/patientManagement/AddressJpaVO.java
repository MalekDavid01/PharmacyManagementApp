package com.SEG3502.UYP_PMS.infrastructure.jpa.entities.patientManagement;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class AddressJpaVO {
    @Column(name="street", nullable= false)
    private String street;

    @Column(name = "street_number", nullable = false)
    private int streetNumber;

    @Column(name = "unit")
    private Integer unit;

    @Column(name="city", nullable= false)
    private String city;

    @Column(name="postal_code", nullable= false)
    private String postalCode;

    public AddressJpaVO(){
    }
    public AddressJpaVO(
            String street,
            int streetNumber,
            Integer unit,
            String city,
            String postalCode
    ) {
        this.street = street;
        this.streetNumber = streetNumber;
        this.unit = unit;
        this.city = city;
        this.postalCode = postalCode;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public int getStreetNumber() {
        return streetNumber;
    }

    public void setStreetNumber(int streetNumber) {
        this.streetNumber = streetNumber;
    }

    public Integer getUnit() {
        return unit;
    }

    public void setUnit(Integer unit) {
        this.unit = unit;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }
}
