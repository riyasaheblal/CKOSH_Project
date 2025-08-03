package com.kyc.model;

public class FIReconReportData {
	private Integer id;
	private String Institution_Code;
	private String FI_Recon_Reports_File_Path;
	private String FI_Recon_Reports_File_Name;
	private String FI_Recon_Reports_Date;
	private String Reports_Upload_Date;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getInstitution_Code() {
		return Institution_Code;
	}

	public void setInstitution_Code(String institution_Code) {
		Institution_Code = institution_Code;
	}

	public String getFI_Recon_Reports_File_Path() {
		return FI_Recon_Reports_File_Path;
	}

	public void setFI_Recon_Reports_File_Path(String fI_Recon_Reports_File_Path) {
		FI_Recon_Reports_File_Path = fI_Recon_Reports_File_Path;
	}

	public String getFI_Recon_Reports_File_Name() {
		return FI_Recon_Reports_File_Name;
	}

	public void setFI_Recon_Reports_File_Name(String fI_Recon_Reports_File_Name) {
		FI_Recon_Reports_File_Name = fI_Recon_Reports_File_Name;
	}

	public String getFI_Recon_Reports_Date() {
		return FI_Recon_Reports_Date;
	}

	public void setFI_Recon_Reports_Date(String fI_Recon_Reports_Date) {
		FI_Recon_Reports_Date = fI_Recon_Reports_Date;
	}

	public String getReports_Upload_Date() {
		return Reports_Upload_Date;
	}

	public void setReports_Upload_Date(String reports_Upload_Date) {
		Reports_Upload_Date = reports_Upload_Date;
	}

}
