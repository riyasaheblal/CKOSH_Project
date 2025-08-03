package com.kyc.model;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class FIReconResponseData {
	private Integer id;
	private String Institution_Code;
	private String FI_Recon_Response_File_Path;
	private String FI_Recon_Response_File_Name;
	private String FI_Recon_Response_Date;
	private String Response_Upload_Date;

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

	public String getFI_Recon_Response_File_Path() {
		return FI_Recon_Response_File_Path;
	}

	public void setFI_Recon_Response_File_Path(String fI_Recon_Response_File_Path) {
		FI_Recon_Response_File_Path = fI_Recon_Response_File_Path;
	}

	public String getFI_Recon_Response_File_Name() {
		return FI_Recon_Response_File_Name;
	}

	public void setFI_Recon_Response_File_Name(String fI_Recon_Response_File_Name) {
		FI_Recon_Response_File_Name = fI_Recon_Response_File_Name;
	}

	public String getFI_Recon_Response_Date() {
		return FI_Recon_Response_Date;
	}

	public void setFI_Recon_Response_Date(String fI_Recon_Response_Date) {
		FI_Recon_Response_Date = fI_Recon_Response_Date;
	}

	public String getResponse_Upload_Date() {
		return Response_Upload_Date;
	}

	public void setResponse_Upload_Date(String response_Upload_Date) {
		Response_Upload_Date = response_Upload_Date;
	}

}
