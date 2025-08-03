package com.kyc.model;

import java.util.Date;

public class SFTPBean
{
    private String institute_id = null;
    private String username = null;
    private String password = null;
    private String timestamp = null;
    private String email_id = null;
    private Date expiry_date = null;
    private String console_data = null;
    private String  Bank_short_name = null;
    public String getBank_short_name()
    {
        return this.Bank_short_name;
    }
    public void setBank_short_name(String Bank_short_name)
    {
        this.Bank_short_name = Bank_short_name;
    }
    public String getInstitute_id()
    {
        return this.institute_id;
    }
    public void setInstitute_id(String institute_id)
    {
        this.institute_id = institute_id;
    }
    public String getUsername()
    {
        return this.username;
    }
    public void setUsername(String username)
    {
        this.username = username;
    }
    public String getPassword()
    {
        return this.password;
    }
    public void setPassword(String password)
    {
        this.password = password;
    }
    public String getTimestamp()
    {
        return this.timestamp;
    }
    public void setTimestamp(String timestamp)
    {
        this.timestamp = timestamp;
    }
    public String getEmail_id()
    {
        return this.email_id;
    }
    public void setEmail_id(String email_id)
    {
        this.email_id = email_id;
    }
  
    public Date getExpiry_date() {
		return expiry_date;
	}
	public void setExpiry_date(Date expiry_date) {
		this.expiry_date = expiry_date;
	}
	public String getConsole_data()
    {
        return this.console_data;
    }
    public void setConsole_data(String console_data)
    {
        this.console_data = console_data;
    }
}