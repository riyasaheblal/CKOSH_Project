package com.kyc.Bankentity;

import java.sql.Timestamp;

import jakarta.persistence.*;

@Entity
@Table(name = "add_ckyc_no_file_log")
public class AddCkycNoFileLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Assuming the ID is auto-incremented
    private int id;

    @Column(name = "filename")
    private String filename;

    @Column(name = "fileuploadtime")
    private Timestamp fileuploadtime;

    @Column(name = "successcount")
    private String successcount;

    @Column(name = "failcount")
    private String failcount;

    @Column(name = "totalcount")
    private String totalcount;

    // Default constructor
    public AddCkycNoFileLog() {
    }

    // Constructor with parameters
    public AddCkycNoFileLog(String filename, Timestamp fileuploadtime, 
                             String successcount, String failcount, String totalcount) {
        this.filename = filename;
        this.fileuploadtime = fileuploadtime;
        this.successcount = successcount;
        this.failcount = failcount;
        this.totalcount = totalcount;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public Timestamp getFileuploadtime() {
        return fileuploadtime;
    }

    public void setFileuploadtime(Timestamp fileuploadtime) {
        this.fileuploadtime = fileuploadtime;
    }

    public String getSuccesscount() {
        return successcount;
    }

    public void setSuccesscount(String successcount) {
        this.successcount = successcount;
    }

    public String getFailcount() {
        return failcount;
    }

    public void setFailcount(String failcount) {
        this.failcount = failcount;
    }

    public String getTotalcount() {
        return totalcount;
    }

    public void setTotalcount(String totalcount) {
        this.totalcount = totalcount;
    }

    // Override toString method for better readability
    @Override
    public String toString() {
        return "AddCkycNoFileLog{" +
                "id=" + id +
                ", filename='" + filename + '\'' +
                ", fileuploadtime=" + fileuploadtime +
                ", successcount='" + successcount + '\'' +
                ", failcount='" + failcount + '\'' +
                ", totalcount='" + totalcount + '\'' +
                '}';
    }
}

