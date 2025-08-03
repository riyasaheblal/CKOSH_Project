package com.kyc.BankRepository;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.kyc.Bankentity.CKYCCityMaster;






@Repository
public interface CkycCityMasterRepository extends JpaRepository<CKYCCityMaster, Integer> {
	@Query(value = "SELECT CKYC_CITY_MASTER_PIN_CODE AS pincode, CKYC_CITY_MASTER_DISTRICT AS district , CKYC_CITY_MASTER_STATE_NAME as statename FROM CKYC_CITY_MASTER WHERE CKYC_CITY_MASTER_PIN_CODE = :pincode", nativeQuery = true)
	Map<String, Object> checkPincode(@Param("pincode") String pincode);


	

	//santosh .s 
	List<CKYCCityMaster> findByUpdatedBy(String userid);
	
	
	@Modifying
	@Transactional
	@Query(value = "INSERT INTO CKYC_CITY_MASTER (CKYC_CITY_MASTER_PIN_CODE, CKYC_CITY_MASTER_DISTRICT, CKYC_CITY_MASTER_STATE_NAME, CKYC_CITY_MASTER_STATE_CODE, PIN_CODE, DISTRICT, STATE_CODE, STATE_NAME, updated_by, updated_on) "
			+ "VALUES (:pincode, :district, :stateName, :stateCode, '', NULL, NULL, NULL, :updatedBy, :updatedOn)", nativeQuery = true)
	int insertFileUploadData(
			@Param("pincode") String pincode,
			@Param("district") String district,
			@Param("stateName") String stateName,
			@Param("stateCode") String stateCode,
			@Param("updatedBy") String updatedBy,
			@Param("updatedOn") Timestamp updatedOn);



	@Query(value = "SELECT DISTINCT CKYC_CITY_MASTER_STATE_CODE, CKYC_CITY_MASTER_STATE_NAME " +
			"FROM CKYC_CITY_MASTER WHERE CKYC_CITY_MASTER_STATE_CODE <> ''", nativeQuery = true)
	List<Object[]> getStateName();

	@Modifying
	@Transactional
	@Query(value = "UPDATE CKYC_CITY_MASTER "
			+ "SET CKYC_CITY_MASTER_STATE_CODE = :statecode, CKYC_CITY_MASTER_DISTRICT = :district, CKYC_CITY_MASTER_STATE_NAME = :stateName, "
			+ "updated_by = :updatedBy, updated_on = :updatedOn "
			+ "WHERE CKYC_CITY_MASTER_PIN_CODE = :pincode", nativeQuery = true)
	int  updatePincode(
			@Param("pincode") String pincode,
			@Param("statecode") String statecode,
			@Param("district") String district,
			@Param("stateName") String stateName,
			@Param("updatedBy") String updatedBy,
			@Param("updatedOn") Timestamp updatedOn);


	@Query(value = "SELECT DISTINCT JSON_UNQUOTE(JSON_EXTRACT(residential_address, '$.pinCode')) AS pincode " +
			"FROM ckyc_data " +
			"WHERE errordetails LIKE '%Please enter a valid Permanent District code, PIN is not matching with District entered%'", 
			nativeQuery = true)
	List<String> getFailedPincode();



	@Modifying
	@Transactional
	@Query(value = "UPDATE CKYC_CITY_MASTER " +
			"SET CKYC_CITY_MASTER_DISTRICT = :district, " +
			"updated_by = :updatedBy, " +
			"updated_on = :updatedOn " +
			"WHERE CKYC_CITY_MASTER_PIN_CODE = :pincode", nativeQuery = true)
	int updateFailedPincode(
			@Param("pincode") String pincode,
			@Param("district") String district,
			@Param("updatedBy") String updatedBy,
			@Param("updatedOn") Timestamp updatedOn);

}
