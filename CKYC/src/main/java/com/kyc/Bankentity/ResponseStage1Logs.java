package com.kyc.Bankentity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ResponseStage_1_Logs")
public class ResponseStage1Logs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "Batch_number", length = 255)
    private String batchNumber;

    @Column(name = "Description", length = 255)
    private String description;

    @Column(name = "ResponseFile_name", length = 500)
    private String responseFileName;

    @Column(name = "timestamp")
    private LocalDateTime timestamp;

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getResponseFileName() {
        return responseFileName;
    }

    public void setResponseFileName(String responseFileName) {
        this.responseFileName = responseFileName;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    // Optional: Override toString, hashCode, and equals methods

    @Override
    public String toString() {
        return "ResponseStage1Logs{" +
                "id=" + id +
                ", batchNumber='" + batchNumber + '\'' +
                ", description='" + description + '\'' +
                ", responseFileName='" + responseFileName + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }

	
}

