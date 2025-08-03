package com.kyc.model;

import org.springframework.context.annotation.Configuration;

@Configuration
public class PendingForApprovalRequest {
	private String type;
    private String searchId;
    private String token;
    private String action;
    private String startDate;
    private String endDate;
    private int start;
    private int length;
    private String branch;
    private String role;
    private String username;
    private String rowId;
    private String comment ;
    
    
    
    

	/**
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * @param comment the comment to set
	 */
	public void setComment(String comment) {
		this.comment = comment;
	}

	/**
	 * @return the username
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * @param username the username to set
	 */
	public void setUsername(String username) {
		this.username = username;
	}

	/**
	 * @return the rowId
	 */
	public String getRowId() {
		return rowId;
	}

	/**
	 * @param rowId the rowId to set
	 */
	public void setRowId(String rowId) {
		this.rowId = rowId;
	}

	
	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public String getType()
    {
        return type;
    }
    public void setType (String type)
    {
        this.type = type;
    }
    public int getStart()
    {
        return start;
    }
    public void setStart (int start)
    {
        this.start = start;
    }
    public int getLength()
    {
        return length;
    }
    public void setLength (int length)
    {
        this.length = length;
    }
    public String getStartDate()
    {
        return startDate;
    }
    public void setStartDate (String startDate)
    {
        this.startDate = startDate;
    }
    public String getEndDate()
    {
        return endDate;
    }
    public void setEndDate (String end_Date)
    {
        this.endDate = end_Date;
    }
    public String getAction()
    {
        return action;
    }
    public void setAction (String action)
    {
        this.action = action;
    }
    public String getSearchId()
    {
        return searchId;
    }
    public void setSearchId (String searchId)
    {
        this.searchId = searchId;
    }
    public String getToken()
    {
        return token;
    }
    public void setToken (String token)
    {
        this.token = token;
    }
}
