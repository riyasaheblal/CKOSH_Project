package com.kyc.Bankentity;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "CKYC_CITY_MASTER")
public class CKYCCityMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CKYC_CITY_MASTER_PIN_CODE")
    private int pinCode; // Primary Key

    @Column(name = "CKYC_CITY_MASTER_DISTRICT", length = 45)
    private String district;

    @Column(name = "CKYC_CITY_MASTER_STATE_CODE", length = 45)
    private String stateCode;

    @Column(name = "CKYC_CITY_MASTER_STATE_NAME", length = 45)
    private String stateName;

    @Column(name = "PIN_CODE", length = 255)
    private String pinCodeString; // Duplicate field with similar purpose, assuming it's not primary key

    @Column(name = "DISTRICT", length = 255)
    private String districtString; // Duplicate field

    @Column(name = "STATE_CODE", length = 255)
    private String stateCodeString; // Duplicate field

    @Column(name = "STATE_NAME", length = 255)
    private String stateNameString; // Duplicate field

    @Column(name = "updated_by")
    private String updatedBy;

    @Column(name = "updated_on")
    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedOn;

    // Getters and Setters

    public int getPinCode() {
        return pinCode;
    }

    public void setPinCode(int pinCode) {
        this.pinCode = pinCode;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getStateCode() {
        return stateCode;
    }

    public void setStateCode(String stateCode) {
        this.stateCode = stateCode;
    }

    public String getStateName() {
        return stateName;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }

    public String getPinCodeString() {
        return pinCodeString;
    }

    public void setPinCodeString(String pinCodeString) {
        this.pinCodeString = pinCodeString;
    }

    public String getDistrictString() {
        return districtString;
    }

    public void setDistrictString(String districtString) {
        this.districtString = districtString;
    }

    public String getStateCodeString() {
        return stateCodeString;
    }

    public void setStateCodeString(String stateCodeString) {
        this.stateCodeString = stateCodeString;
    }

    public String getStateNameString() {
        return stateNameString;
    }

    public void setStateNameString(String stateNameString) {
        this.stateNameString = stateNameString;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Date getUpdatedOn() {
        return updatedOn;
    }

    public void setUpdatedOn(Date updatedOn) {
        this.updatedOn = updatedOn;
    }

    @Override
    public String toString() {
        return "CKYCCityMaster{" +
                "pinCode=" + pinCode +
                ", district='" + district + '\'' +
                ", stateCode='" + stateCode + '\'' +
                ", stateName='" + stateName + '\'' +
                ", pinCodeString='" + pinCodeString + '\'' +
                ", districtString='" + districtString + '\'' +
                ", stateCodeString='" + stateCodeString + '\'' +
                ", stateNameString='" + stateNameString + '\'' +
                ", updatedBy='" + updatedBy + '\'' +
                ", updatedOn=" + updatedOn +
                '}';
    }
}
