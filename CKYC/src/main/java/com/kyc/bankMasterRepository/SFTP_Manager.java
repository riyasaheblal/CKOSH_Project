package com.kyc.bankMasterRepository;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date; // java.util.Date for regular date handling
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.stereotype.Repository;

import com.kyc.BankConfig.JdbcTemplateAcess;
import com.kyc.Bankentity.UserMaster;
import com.kyc.config.CustomLogger;
import com.kyc.constant.AESUtils;
import com.kyc.model.CkycNumberSmsUpdate;
import com.kyc.model.SFTPBean;
import com.kyc.model.SFTPDetails;
import com.kyc.model.UserMasterValidate;
import com.kyc.model.bankMaster;
@Repository
public class SFTP_Manager {

	@Autowired
	private JdbcTemplateAcess jdbAcess;
	@Autowired
	private AESUtils AES;



	public int updateBatchCreationFlag(String institution_id, String button) {
		String query = null;

		// Determine the query based on the button input
		if (button.equalsIgnoreCase("1")) {
			query = "UPDATE Bank_Master SET batch_creation_flag = 'Y' WHERE Bank_Master_Institution = ? AND batch_creation_flag = 'N'";
		} else if (button.equalsIgnoreCase("2")) {
			query = "UPDATE Bank_Master SET legal_batch_creation_flag = 'Y' WHERE Bank_Master_Institution = ? AND legal_batch_creation_flag = 'N'";
		}

		// If the query is not null, execute the update and return the number of rows affected
		if (query != null) {
			return jdbAcess.Connect2BankDB("BankMaster", "1").update(query, institution_id);
		} else {
			// If no valid button was found, print the query for debugging and return 0
			System.out.println("Invalid button or query not set. Query: " + query + ", Institution ID: " + institution_id);
			return 0;
		}
	}

	public boolean batchCreationLog(String institution_id, String bankCode, Timestamp timestamp, String result, String batch_Type) {
		// SQL query for inserting a log into the Batch_creation_log table
		String query = "INSERT INTO Batch_creation_log(institute_code, bank_short_name, timestamp, result, Batch_Type) VALUES(?, ?, ?, ?, ?)";

		// Assuming jdbAcess.Connect2BankDB() method connects to the database and returns an appropriate JdbcTemplate or JdbcExecutor
		try {
			// Execute the query with the provided parameters
			int rowsAffected = jdbAcess.Connect2BankDB("BankMaster", "1").update(query, institution_id, bankCode, timestamp, result, batch_Type);

			// Return true if one or more rows were inserted successfully
			return rowsAffected > 0;
		} catch (Exception e) {
			// Handle exceptions (log or rethrow if necessary)
			e.printStackTrace();
			return false;
		}
	}

	public int checkSFTPEntry(String institution_id) {
		String query = "select count(1) as count from SFTP_Details where institute_id=?";
		return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{institution_id}, Integer.class);
	}

	public String legalquery(String institution_id) {
		String query="select legal_batch_creation_flag as flag from Bank_Master where Bank_Master_Institution=?";
		return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{institution_id}, String.class);		
	}
	
	
	public String legalbatchquery(String bankcode) {
		String query="select legal_batch_creation_flag as flag from Bank_Master where Bank_Master_Short_Name=?";
		return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{bankcode}, String.class);		
	}

	public String invidualquery(String institution_id) {
		String query = "SELECT batch_creation_flag AS flag FROM Bank_Master WHERE Bank_Master_Institution = ?";
		try {
			// Query for the batch_creation_flag
			return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{institution_id}, String.class);
		} catch (EmptyResultDataAccessException e) {
			// If no rows are returned, return a default value (e.g., "N")
			return "N";
		}
	}

	public String invidualbatchquery(String bankcode) {
		String query = "SELECT batch_creation_flag AS flag FROM Bank_Master WHERE Bank_Master_Short_Name = ?";
		try {
			// Query for the batch_creation_flag
			return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{bankcode}, String.class);
		} catch (EmptyResultDataAccessException e) {
			// If no rows are returned, return a default value (e.g., "N")
			return "N";
		}
	}

	public String getExpiryDate(String loginId) {
		String query="SELECT expiry_date FROM SFTP_Details  WHERE institute_id = ?";
		System.out.println(query);
		try {
			// Query for the batch_creation_flag
			return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{loginId}, String.class);
		} catch (EmptyResultDataAccessException e) {
			// If no rows are returned, return a default value (e.g., "N")
			return "N";
		}

	}

	public int checkExpiryDateIsGoingToExpired(String loginId) {
		String query="SELECT COUNT(1) AS count FROM SFTP_Details WHERE institute_id = ? AND CURRENT_DATE BETWEEN DATE_SUB(expiry_date, INTERVAL 4 DAY) AND expiry_date";

//		String query="select count(1) as count from SFTP_Details where institute_id = ? and CONVERT(CURRENT_DATE(),DATE) between CONVERT(expiry_date-4,DATE) and CONVERT(expiry_date,DATE)";
		return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{loginId}, Integer.class);		
	}


	public String getrecordinbatches(String bankCode) {
		String query="Select record_in_batches from Bank_Master where Bank_Master_Short_Name=?";
		try {
			// Query for the batch_creation_flag
			return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{bankCode}, String.class);
		} catch (EmptyResultDataAccessException e) {
			// If no rows are returned, return a default value (e.g., "N")
			return "N";
		}	}
	public int checkExpiryAlreadyExpired(String loginId) {
		String query="SELECT count(1) as count FROM SFTP_Details  WHERE institute_id = ? AND expiry_date < CURRENT_DATE";
		return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{loginId}, Integer.class);				
	}

	public Map<String, String> getUsernamePassword(String institution_id) {
		Map<String, String> map = new HashMap<>();

		// SQL query to get username and password for the given institution_id
		String query = "SELECT username, password FROM SFTP_Details WHERE institute_id = ?";

		try {
			// Execute the query and map the result to a Map using RowMapper
			map = jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{institution_id}, 
					(rs, rowNum) -> {
						Map<String, String> resultMap = new HashMap<>();
						resultMap.put("username", rs.getString("username"));
						resultMap.put("password", rs.getString("password"));
						return resultMap;
					});
		} catch (Exception e) {
			// Handle exception if needed (log or rethrow)
			e.printStackTrace();
		}

		return map;
	}

	public int checkExpiryDate(String institution_id, int days) {
		// Correct SQL with parameterized query for "days"
		String query = "select count(1) as count from SFTP_Details where institute_id = ? and expiry_date < CONVERT(CURRENT_DATE()-?,DATE)";


		// Using jdbAcess to execute the query, passing institution_id and days as parameters
		return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{institution_id, days}, Integer.class);
	}

	public String getUsername(String batchId) {
		String query = "select username from SFTP_Details where institute_id=?";
		try {
			return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{batchId}, String.class);
		}
		catch (Exception e) {
			e.printStackTrace();
			return "N";
		}
	}

	public int insertupdateSFTPDetails(String institution_id, String username, String password, int counter,String email_id,
			String exp_date) {
		int count = 0;
		String query = null;
		try {
			if (counter == 1) {
				System.out.println("update");
				// Update query when the counter is 1 (indicating an update operation)
				query = "update SFTP_Details set username=?,password=?,timestamp= CURRENT_TIMESTAMP(),email_id=?,expiry_date=STR_TO_DATE(?,'%Y-%m-%d') where institute_id = ?";
				count = jdbAcess.Connect2BankDB("BankMaster", "1").update(query, username, password,email_id, exp_date, institution_id);
			} else {
				System.out.println("insert");

				// Insert query when the counter is not 1 (indicating an insert operation)
				query = "insert into SFTP_Details (institute_id,username,password,timestamp,email_id,expiry_date) values (?,?,?,CURRENT_TIMESTAMP(),?,STR_TO_DATE(?,'%Y-%m-%d'))";
				count = jdbAcess.Connect2BankDB("BankMaster", "1").update(query, institution_id, username, password,email_id,  exp_date);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return count; // Return the number of rows affected (should be 1 for a successful operation)
	}

	//	public List<SFTPBean> getAllSFTPCredentials() {
	//		List<SFTPBean> list = new ArrayList();
	//	    String query = null;
	//	    
	//	    try {
	//	        query = "select * from SFTP_Details";
	//	        String DecryptedPass = null;
	//	        String bankname = null;
	//	        while (rs != null && rs.next()) {
	//	            SFTPBean bean = new SFTPBean();
	//	            bean.setInstitute_id(rs.getString("institute_id"));
	//
	//	        }
	//	    }
	//	    catch (Exception e) {
	//			// TODO: handle exception
	//		}
	//	    
	//	    return null;
	//	}


	public List<SFTPBean> getAllSFTPCredentials() {
		List<SFTPBean> list = new ArrayList<>();
		try {
			// Using JPQL to fetch all SFTP details from the database
			String query = "SELECT * FROM SFTP_Details";  // JPQL query
			List<SFTPDetails> results = jdbAcess.Connect2BankDB("BankMaster", "1").query(query, new BeanPropertyRowMapper<>(SFTPDetails.class));
			//        List<SFTPDetails> results = jdbAcess.Connect2BankDB("BankMaster", "1").queryForList(query, SFTPDetails.class);
			for (SFTPDetails sftp : results) {
				if(sftp==null) {
					System.out.println("No data is present");

				}
				SFTPBean bean = new SFTPBean();
				bean.setInstitute_id(sftp.getInstituteId());

				// Assuming you have a method to get bank details from the database using the institute ID
				String bankname = getBank_Master_Details(sftp.getInstituteId());
				bean.setUsername(sftp.getUsername());

				String decryptedPass = null;
				try {
					decryptedPass=AES.decrypt(sftp.getPassword());

					if(decryptedPass==null || decryptedPass.isEmpty()) {
						decryptedPass = decrypt(sftp.getPassword());

					}
					bean.setPassword(decryptedPass);
				} catch (Exception e) {
					bean.setPassword(sftp.getPassword()); // If decryption fails, store the raw password
				}

				bean.setExpiry_date(sftp.getExpiryDate());
				bean.setEmail_id(sftp.getEmailId());

				// Combine the values to create the console data string
				bean.setConsole_data(bankname + "|" + bean.getInstitute_id() + "|" + bean.getUsername() + "|" + bean.getPassword() + "|" + bean.getExpiry_date() + "|" + bean.getEmail_id());

				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	private String getBank_Master_Details(String instituteId) {
		String bank_name = null;
		System.out.println(instituteId+":: instituteId");
		try {
			String query = "Select Bank_Master_Short_Name from Bank_Master where Bank_Master_Institution=?";
			bank_name= jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{instituteId}, String.class);

			return bank_name;
		}catch (Exception e) {
			System.out.println("Checking Where that InstitutionID is present or not so basically its not present in bankmaster check this instituteId::  "+ instituteId);
			//e.printStackTrace();
			return null;}
	}


	public  String decrypt(String cipherText) {
		String secret = "René Über";
		byte[] decryptedData = null;
		cipherText = cipherText.replaceAll(" ", "+");
		byte[] cipherData = Base64.decodeBase64(cipherText.getBytes());
		byte[] saltData = Arrays.copyOfRange(cipherData, 8, 16);
		try {
			MessageDigest md5 = MessageDigest.getInstance("MD5");
			byte[][] keyAndIV = GenerateKeyAndIV(32, 16, 1, saltData, secret.getBytes(StandardCharsets.UTF_8), md5);
			SecretKeySpec key = new SecretKeySpec(keyAndIV[0], "AES");
			IvParameterSpec iv = new IvParameterSpec(keyAndIV[1]);
			if (cipherData.length < 16) {
				System.err.println("Error: CipherData length is too short (" + cipherData.length + "). Expected at least 16.");
				return null;
			}

			byte[] encrypted = Arrays.copyOfRange(cipherData, 16, cipherData.length);

			Cipher aesCBC = Cipher.getInstance("AES/CBC/PKCS5Padding");
			aesCBC.init(2, key, iv);
			decryptedData = aesCBC.doFinal(encrypted);
		} catch (Exception e) {
			e.printStackTrace();
		} 
		String decryptedText = new String(decryptedData, StandardCharsets.UTF_8);
		return decryptedText;
	}


	public static byte[][] GenerateKeyAndIV(int keyLength, int ivLength, int iterations, byte[] salt, byte[] password, MessageDigest md) {
		int digestLength = md.getDigestLength();
		int requiredLength = (keyLength + ivLength + digestLength - 1) / digestLength * digestLength;
		byte[] generatedData = new byte[requiredLength];
		int generatedLength = 0;
		try {
			md.reset();
			while (generatedLength < keyLength + ivLength) {
				if (generatedLength > 0)
					md.update(generatedData, generatedLength - digestLength, digestLength); 
				md.update(password);
				if (salt != null)
					md.update(salt, 0, 8); 
				md.digest(generatedData, generatedLength, digestLength);
				for (int i = 1; i < iterations; i++) {
					md.update(generatedData, generatedLength, digestLength);
					md.digest(generatedData, generatedLength, digestLength);
				} 
				generatedLength += digestLength;
			} 
			byte[][] result = new byte[2][];
			result[0] = Arrays.copyOfRange(generatedData, 0, keyLength);
			if (ivLength > 0)
				result[1] = Arrays.copyOfRange(generatedData, keyLength, keyLength + ivLength); 
			return result;
		} catch (Exception e) {
			throw new RuntimeException(e);
		} finally {
			Arrays.fill(generatedData, (byte)0);
		} 
	}

	public String checkflag(String bankCode) {
		String query = "Select ckyc_assigned_flag from Bank_Master where  Bank_Master_Short_Name=?";
		return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{bankCode}, String.class);		
	}

//	public int checktime(String bankCode) {
//		String query ="SELECT COUNT(*) FROM Bank_Master WHERE ckyc_assigned_flag = 'Y' AND Bank_Master_Short_Name = ? AND ckyc_bulk_assigned_date_time <= NOW() - INTERVAL 1 DAY";
//		return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{bankCode}, Integer.class);		
//
//	}
	
	
	
	public int checktime(String bankCode) {
		String query ="SELECT COUNT(*) FROM Bank_Master WHERE Bank_Master_Short_Name =? AND ckyc_assigned_flag = 'Y' AND DATE(ckyc_bulk_assigned_date_time) = CURDATE()";
		return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{bankCode}, Integer.class);		

	}


//	public int insertflag(String bankCode, String branchIdValue, String fromDate, String toDate, LocalDateTime localDateTime, String entity) {
//		String query = "UPDATE Bank_Master SET ckyc_assigned_flag = 'Y', " +
//				"ckyc_bulk_assigned_date_time = ?, from_ckyc_date = ?, to_ckyc_date = ?, branch_id = ? ,ckycAssignedEntity= ?" +
//				"WHERE Bank_Master_Short_Name = ?";
//
//		Timestamp timestamp = Timestamp.valueOf(localDateTime);
//		return jdbAcess.Connect2BankDB("BankMaster", "1").update(query, timestamp, fromDate, toDate, branchIdValue,entity, bankCode);
//	}

	
//	public int insertflag(String bankCode, LocalDateTime localDateTime) {
//		String query = "UPDATE Bank_Master SET ckyc_assigned_flag = 'Y', ckyc_bulk_assigned_date_time=? WHERE Bank_Master_Short_Name = ?";
//		return jdbAcess.Connect2BankDB("BankMaster", "1").update(query, bankCode);
//	}
//	
	public int insertflag(String bankCode, LocalDateTime localDateTime) {
	    String query = "UPDATE Bank_Master SET ckyc_assigned_flag = 'Y', ckyc_bulk_assigned_date_time = ? WHERE Bank_Master_Short_Name = ?";
	    
	    return jdbAcess.Connect2BankDB("BankMaster", "1").update(
	        query,
	        new Object[]{localDateTime, bankCode}
	    );
	}


//	public UserMaster checkMobileNo(String username, String bankcode) {
//	//    String query = "SELECT * FROM User_Master WHERE User_Master_User_Name = ? AND User_Master_Password = ? AND mobile_no != ''";
//	    String query = "SELECT * FROM User_Master WHERE User_Master_User_Name = ? ";
//
//	    try {
//	        return jdbAcess.Connect2BankDB(bankcode, "2").queryForObject(
//	            query,
//	            new Object[]{username},
//	            new BeanPropertyRowMapper<>(UserMaster.class)
//	        );
//	    } catch (EmptyResultDataAccessException e) {
//	        return null; // No result found
//	    }
//	}

	public UserMasterValidate checkMobileNo(String username, String bankcode) {
	    if (username == null || username.trim().isEmpty()) {
	        return null; // Optional: early exit if username is invalid
	    }

	    String query = "SELECT * FROM User_Master WHERE User_Master_User_Name = ?";

	    try {
	        return jdbAcess.Connect2BankDB(bankcode, "2").queryForObject(
	            query,
	            new Object[]{username},
	            new BeanPropertyRowMapper<>(UserMasterValidate.class)
	        );
	    } catch (EmptyResultDataAccessException e) {
	        return null; // No result found
	    }
	}


	
	//done by riya
	public bankMaster rootingQuery(String bankcode) {
		String query = "SELECT Bank_Master_Name, Bank_Master_Short_Name, Bank_Logo, Bank_Master_Institution, batch_creation_flag, legal_batch_creation_flag, record_in_batches,loginvalidation,indiCkycFlag,legalCkycFlag"
				+ " FROM Bank_Master WHERE Bank_Master_Short_Name = ?";

		List<bankMaster> results = jdbAcess.Connect2BankDB("BankMaster", "1").query(query, new Object[]{bankcode}, new BeanPropertyRowMapper<>(bankMaster.class));

		if (results.size() == 1) {
			return results.get(0);  // Return the single result
		} else if (results.size() > 1) {
			// Log or handle the situation where multiple results were found
			// For example, you could return the first result or throw an exception
			CustomLogger.log("Multiple results found for bankcode: " + bankcode,"W");
			return results.get(0);  // Return the first result (or handle as needed)
		} else {
			return null;  // No results found
		}
	}


	//CkycNumberSmsUpdate 
	public CkycNumberSmsUpdate ckycSmsUser(String bankCode) {
		System.out.println(bankCode);
	    String query = "SELECT * FROM OTP_SMS_Config WHERE Bank_Name = ?";
	    System.out.println(query);

	    return jdbAcess
	            .Connect2BankDB("BankMaster", "1")
	            .queryForObject(
	                query,
	                new Object[]{bankCode},
	                new BeanPropertyRowMapper<>(CkycNumberSmsUpdate.class)
	            );
	}

	//Bankmaster
	public bankMaster checkBankmaster(String bankCode) {
	    String query = "select * from Bank_Master where Bank_Master_Short_Name=?";

	    return jdbAcess
	            .Connect2BankDB("BankMaster", "1")
	            .queryForObject(
	                query,
	                new Object[]{bankCode},
	                new BeanPropertyRowMapper<>(bankMaster.class)
	            );
	}
	
	
	
	public Date parseDateString(String dateStr) {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		try {
			return formatter.parse(dateStr); // This will parse the string into a java.util.Date object
		} catch (ParseException e) {
			e.printStackTrace();
			return null; // Or handle as appropriate
		}
	}

	// Method to convert java.util.Date to java.sql.Date
	public Date convertToSqlDate(Date utilDate) {
		return new Date(utilDate.getTime()); // Convert java.util.Date to java.sql.Date
	}

	public Date getRecentModDate() {
		String query = "SELECT date FROM Recent_Modification ORDER BY date DESC LIMIT 1";

		try {
			String dateString = jdbAcess.Connect2BankDB("BankMaster", "1")
					.queryForObject(query, String.class);
			Date utilDate = parseDateString(dateString);
			return convertToSqlDate(utilDate); // Convert to java.sql.Date and return

		} catch (Exception e) {
			e.printStackTrace();
			return null; // Or handle as appropriate
		}
	}

	public Map<String, String> ipUserPwd(String institutionId) {
		String query = "SELECT sftp.username, sftp.password, bm.PhysicalWebIP " +
				"FROM SFTP_Details sftp " +
				"JOIN Bank_Master bm ON sftp.institute_id = bm.Bank_Master_Institution " +
				"WHERE sftp.institute_id = ?";

		// Query the database and map the result to a Map
		return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{institutionId}, (rs, rowNum) -> {
			Map<String, String> result = new HashMap<>();
			result.put("username", rs.getString("username"));
			result.put("password", rs.getString("password"));
			result.put("PhysicalWebIP", rs.getString("PhysicalWebIP"));
			return result;
		});
	}

	public String getbulklimit(String bankCode) {
		String query = "Select bulk_delete_limit from Bank_Master where  Bank_Master_Short_Name=?";
		return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{bankCode}, String.class);		
	}

	public int updateBankMaster(String bankCode) {
		String query = "UPDATE Bank_Master SET record_in_batches = '100', noOfBatches_ValueFromTable = '25' WHERE Bank_Master_Institution = ?";

		return jdbAcess.Connect2BankDB("BankMaster", "1").update(query, bankCode);

	}
	
	
	public String fetchCaptchaOtp(String name, String pwd, String bankCode) {
	    String query = "SELECT validationcode FROM User_Master WHERE User_Master_User_Name = ? AND User_Master_Password = ?";
	    System.out.println(query+ " "+name+" "+pwd+" "+bankCode); // consider masking sensitive info in real logs
	    return jdbAcess.Connect2BankDB(bankCode, "2").queryForObject(
	        query,
	        new Object[]{name, pwd},
	        String.class
	    );
	}



	
	public void updateCaptchaUser(String name, String pwd, String bankCode, String validationcode, LocalDateTime now) {
	    String query = "UPDATE User_Master SET validationcode=? ,validateotptime=? WHERE User_Master_User_Name = ? AND User_Master_Password = ?";

	    jdbAcess.Connect2BankDB(bankCode, "2").update(
	        query,
	        new Object[]{validationcode,now, name, pwd}
	    );
	}

	public int refresh2fa(String name, String pwd, String bankcode) {
	    String query = "UPDATE User_Master SET validationcode = NULL , validateotptime = NULL WHERE User_Master_User_Name = ? AND User_Master_Password = ?";

	    return jdbAcess.Connect2BankDB(bankcode, "2").update(
	        query,
	        new Object[]{name, pwd}
	    );
	}

	public int withinExpiry(String institution_id) {
	    String query = "SELECT COUNT(*) FROM BankMaster.SFTP_Details WHERE expiry_date >= CURDATE() AND institute_id = ?";
	    
	    return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(
	        query,
	        new Object[]{institution_id},
	        Integer.class
	    );
	}


	public int updaterecordinbatchesInd(String bankCode,int value,String flag ,int batchSize) {
		System.out.println(batchSize+" "+value+" "+flag+" "+bankCode+" ==================================");
	    String query = "UPDATE Bank_Master SET record_in_batches = ?,noOfBatches_ValueFromTable=?,batch_creation_flag=? WHERE Bank_Master_Short_Name = ?";
	    return jdbAcess.Connect2BankDB("BankMaster", "1").update(
	        query,
	        new Object[]{batchSize,value,flag ,bankCode}
	    );
	}
	
	
	public int updaterecordinbatchesLegal(String bankCode,int value,String flag ,int batchSize) {
	    String query = "UPDATE Bank_Master SET record_in_batches = ?,noOfBatches_ValueFromTable=?,legal_batch_creation_flag=? WHERE Bank_Master_Short_Name = ?";
	    return jdbAcess.Connect2BankDB("BankMaster", "1").update(
	        query,
	        new Object[]{batchSize,value,flag ,bankCode}
	    );
	}

	public void updateSuccessSignIn(Integer idUser_Master, String bankCode) {
	    String query = "UPDATE User_Master SET signinAttempt = 0 WHERE idUser_Master = ?";
	    
	    jdbAcess.Connect2BankDB(bankCode, "2").update(
	        query,
	        new Object[]{idUser_Master}
	    );
	}

	public void updatefailedsignin(Integer idUser_Master, String bankCode) {
		 String query = "UPDATE User_Master SET signinAttempt = signinAttempt + 1 WHERE idUser_Master=?";
		    
		    jdbAcess.Connect2BankDB(bankCode, "2").update(
		        query,
		        new Object[]{idUser_Master}
		    );		
	}

	public int addMobile(String name, String pwd, String bankcode, String mobileNumber) {
	    String query = "UPDATE User_Master SET mobile_no = ? WHERE User_Master_User_Name = ? AND User_Master_Password = ?";

	    try {
	        int rowsAffected = jdbAcess
	            .Connect2BankDB(bankcode, "2")
	            .update(query, mobileNumber, name, pwd);

	        if (rowsAffected > 0) {
	            System.out.println("Mobile number updated successfully for user: " + name);
	        } else {
	            System.out.println("No matching user found. Update failed.");
	        }

	        return rowsAffected;
	    } catch (Exception e) {
	        System.err.println("Error while updating mobile number: " + e.getMessage());
	        return -1; // Use -1 to indicate an error occurred
	    }
	}






	
	
	
	// below method is added to check  legal is enable or not
	public String isLegalModuleEnabled(String institution_id) {
		String query="select enableLegalModule  from Bank_Master where Bank_Master_Institution=?";
		return jdbAcess.Connect2BankDB("BankMaster", "1").queryForObject(query, new Object[]{institution_id}, String.class);		
	}


}
