package com.kyc.model;

public class CKYCDataResponse {
    private String constitutionType;
    private Integer id;

    public CKYCDataResponse(String constitutionType, Integer id) {
        this.constitutionType = constitutionType;
        this.id = id;
    }

	public String getConstitutionType() {
		return constitutionType;
	}

	public void setConstitutionType(String constitutionType) {
		this.constitutionType = constitutionType;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

    
    
    
}

