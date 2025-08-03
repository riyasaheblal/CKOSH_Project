package com.kyc.Bankentity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Date;
import java.sql.Timestamp;

@Entity
@Table(name = "Logging_user_action")
public class LoggingUserAction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "action", length = 255)
    private String action;

    @Column(name = "customer_id", length = 255)
    private String customerId;

    @Column(name = "row_id")
    private Integer rowId;

    @Column(name = "timestamp", nullable = false)
    private Timestamp timestamp;

    @Column(name = "user", length = 255)
    private String user;

    @Column(name = "Batch_ID", length = 255)
    private String batchId;

    
    
    public LoggingUserAction(String action, String customerId, Integer rowId, String userid, Timestamp date) {
		super();
		this.action = action;
		this.customerId = customerId;
		this.rowId = rowId;
		this.user = userid;
		 this.timestamp = date;
	}

	// Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public Integer getRowId() {
        return rowId;
    }

    public void setRowId(Integer rowId) {
        this.rowId = rowId;
    }

 
    public Timestamp getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getBatchId() {
        return batchId;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

   
    
    
}
