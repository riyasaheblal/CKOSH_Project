package com.kyc.model;


public class CKYC_CustomerFullName {
	 private String prefix;
	 private String firstName;
	 private String middleName;
	 private String lastName;
	public String getPrefix() {
		return prefix;
	}
	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getMiddleName() {
		return middleName;
	}
	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	public CKYC_CustomerFullName(String prefix, String firstName, String middleName, String lastName)
    {
        this.prefix = prefix;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
    }
	public CKYC_CustomerFullName() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
}

