package com.kyc.service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.kyc.BankRepository.CkycDataRelatedCustomerRepository;
import com.kyc.model.CKYC_Attachments_Legal;
import com.kyc.model.DataTableCustomersLegal;
import com.kyc.model.GuardianDetails;
import com.kyc.model.LegalCustomer;
import com.kyc.model.LegalCustomerDetails;
import com.kyc.model.LegalEntityName;
@Service
public class CustomerDaoPendingRecords_Legal {
	
	@Autowired
	private CkycDataRelatedCustomerRepository cust;
	 private JdbcTemplate jdbcTemplate;

	    // Constructor to inject JdbcTemplate
	    public CustomerDaoPendingRecords_Legal(JdbcTemplate jdbcTemplate) {
	        this.jdbcTemplate = jdbcTemplate;
	    }

	    
	

	    
	    public DataTableCustomersLegal getAllCustomerInNewPendingDisplayLegal(
	            int[] status, int[] recordType, int role, String branchCode, 
	            String search, String action, String Start_Date, String End_Date, 
	            int start, int length) {
	        
	        DataTableCustomersLegal dataTableCustomers = new DataTableCustomersLegal();
	        List<LegalCustomer> customers = new ArrayList<>();
	        int recordsFiltered = 0, recordsTotal = 0;

	        try {
	            String baseQuery = "SELECT id, customer_id, branch_id, fullname, constitutiontype, status, " +
	                    "lastUpdateTime, lastupdateby, errordetails, updateBy_maker, CreateDt, customertype, " +
	                    "customer_details, guardiandetails, linked_customer, decline_reason FROM ckyc_data_relatedcustomer " +
	                    "WHERE status IN (?) AND recordtype IN (?) AND branch_id = ? AND legal_type = 'M' ";

	            String recordsTotalQuery = "SELECT COUNT(*) AS recordstotal FROM ckyc_data_relatedcustomer " +
	                    "WHERE status IN (?) AND recordtype IN (?) AND branch_id = ? AND legal_type = 'M' ";

	            // Add search filter if needed
	            if (search != null && !search.isEmpty()) {
	                baseQuery += "AND customer_id = ?";
	                recordsTotalQuery += "AND customer_id = ?";
	            }

	            // Date filter for specific actions
	            if (Start_Date != null && End_Date != null) {
	                if (action.equals("all")) {
	                    baseQuery += "AND DATE(InsertDt) BETWEEN ? AND ?";
	                    recordsTotalQuery += "AND DATE(InsertDt) BETWEEN ? AND ?";
	                } else if (action.equals("amend")) {
	                    baseQuery += "AND DATE(AmendDt) BETWEEN ? AND ? AND decline_reason IS NULL";
	                    recordsTotalQuery += "AND DATE(AmendDt) BETWEEN ? AND ? AND decline_reason IS NULL";
	                } else if (action.equals("decline")) {
	                    baseQuery += "AND DATE(lastupdatetime) BETWEEN ? AND ? AND decline_reason IS NOT NULL";
	                    recordsTotalQuery += "AND DATE(lastupdatetime) BETWEEN ? AND ? AND decline_reason IS NOT NULL";
	                }
	            }

	            // Pagination limits
	            baseQuery += "LIMIT ?, ?";
	            
	            // Build the parameter array
	            List<Object> params = new ArrayList<>();
	            params.add(status);
	            params.add(recordType);
	            params.add(branchCode);
	            if (search != null && !search.isEmpty()) {
	                params.add(search);
	            }
	            if (Start_Date != null && End_Date != null) {
	                params.add(Start_Date);
	                params.add(End_Date);
	            }
	            params.add(start);
	            params.add(length);

	            // Execute the main query to fetch customers
	            customers = jdbcTemplate.query(baseQuery, params.toArray(), new RowMapper<LegalCustomer>() {
	                @Override
	                public LegalCustomer mapRow(ResultSet rs, int rowNum) throws SQLException {
	                    LegalCustomer customer = new LegalCustomer();
	                    customer.setCustomerId(rs.getString("customer_id"));
	                    customer.setBranch_id(rs.getInt("branch_id"));
	                    customer.setConstitutionType(rs.getString("constitutiontype"));
	                    customer.setLegalentityname(new Gson().fromJson(rs.getString("fullname"), LegalEntityName.class));
	                    customer.setCustDetails(new Gson().fromJson(rs.getString("customer_details"), LegalCustomerDetails.class));
	                    customer.setDocuments(getAttachments_Legal_Related( rs.getString("customer_id")));
	                    customer.setStatus(rs.getInt("status"));
	                    customer.setId(rs.getInt("id"));
	                    customer.setGuardian(new Gson().fromJson(rs.getString("guardiandetails"), GuardianDetails.class));
	                    customer.setLastUpdate(rs.getTimestamp("lastUpdateTime"));
	                    customer.setLastUpdateBy(rs.getString("lastupdateby"));
	                    customer.setCustomerType(rs.getString("customertype"));
	                    customer.setCreateDate(rs.getDate("CreateDt"));
	                    customer.setErrordetails(rs.getString("errordetails") != null ? rs.getString("errordetails") : "NA");
	                    customer.setDecline_reason(rs.getString("decline_reason"));
	                    customer.setUpdateBy_maker(rs.getString("updateBy_maker"));
	                    customer.setLinkedCustomer(rs.getString("linked_customer"));
	                    return customer;
	                }
	            });

	            // Execute the query to count total records
	            recordsTotal = jdbcTemplate.queryForObject(recordsTotalQuery, params.toArray(), Integer.class);

	            
	            
	            // Set the result
	            dataTableCustomers.setCustomers(customers);
	            dataTableCustomers.setRecordsFilteredCount(recordsFiltered);
	            dataTableCustomers.setRecordsCount(recordsTotal);

	        } catch (Exception ex) {
	           // Logger.getLogger(CustomerDaoPendingRecords_Legal.class.getName()).log(Level.SEVERE, null, ex);
	        }

	        return dataTableCustomers;
	    }
	    
	    
	    
	    
	    public List<CKYC_Attachments_Legal> getAttachments_Legal_Related(String customerId) {
	        List<CKYC_Attachments_Legal> customersAttachments = new ArrayList<>();
	        String constitutionType = cust.getConstitutionType(customerId);

	        String sql = "";
	        
	        if ("01".equals(constitutionType)) {
	            sql = "SELECT DISTINCT(ad.Attachment_details_Doc_Type_Id), ad.Attachment_details_File_name, " +
	                  "ad.idAttachment_details, ad.Attachment_details_Customer_id, ad.Attachment_details_Type, " +
	                  "ad.Attachment_detail_Uploader, ad.Attachment_details_Error_Flag, ad.logged_date " +
	                  "FROM (SELECT * FROM Attachment_details_legal WHERE Attachment_details_Customer_id=? ORDER BY logged_date DESC LIMIT 3) AS ad";
	        } else {
	            sql = "SELECT DISTINCT(ad.Attachment_details_Doc_Type_Id), ad.Attachment_details_File_name, " +
	                  "ad.idAttachment_details, ad.Attachment_details_Customer_id, ad.Attachment_details_Type, " +
	                  "ad.Attachment_detail_Uploader, ad.Attachment_details_Error_Flag, ad.logged_date " +
	                  "FROM (SELECT * FROM Attachment_details_legal WHERE Attachment_details_Customer_id=? ORDER BY logged_date DESC LIMIT 3) AS ad";
	        }

	        // Using JdbcTemplate query method
	        List<CKYC_Attachments_Legal> attachmentsList = jdbcTemplate.query(
	            sql, 
	            new Object[]{customerId}, 
	            new RowMapper<CKYC_Attachments_Legal>() {
	                @Override
	                public CKYC_Attachments_Legal mapRow(ResultSet rs, int rowNum) throws SQLException {
	                    CKYC_Attachments_Legal attachment = new CKYC_Attachments_Legal(
	                        rs.getString("idAttachment_details"),
	                        rs.getString("Attachment_details_Customer_id"),
	                        rs.getString("Attachment_details_File_name"),
	                        rs.getString("Attachment_details_Type"),
	                        rs.getString("Attachment_detail_Uploader"),
	                        rs.getString("Attachment_details_Error_Flag"),
	                        rs.getTimestamp("logged_date")
	                    );
	                    attachment.setAttachment_details_Doc_Type_Id(rs.getString("Attachment_details_Doc_Type_Id"));
	                    return attachment;
	                }
	            }
	        );

	        return attachmentsList;
	    }





		public DataTableCustomersLegal test(int[] statusArray, int[] recordType, int role, String branch,
				String customerId, String action, String start_date, String end_date, int start, int length) {
			// TODO Auto-generated method stub
			return null;
		}

}
