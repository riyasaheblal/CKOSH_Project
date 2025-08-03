package com.kyc.BankRepository;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.kyc.Bankentity.Branch_Master;
import com.kyc.model.Branch_MasterDTO;

import jakarta.transaction.Transactional;

@Repository
public interface BranchMasterRepository extends JpaRepository<Branch_Master,Integer>{
	@Query(value="select *  from Branch_Master b where b.Branch_Master_IS_DELETED='N'", nativeQuery=true)
	List<Branch_Master> findbranches();
	

	@Query("SELECT new com.kyc.model.Branch_MasterDTO(b.branch_id, b.cersaiId,b.branch_name) " +
		       "FROM Branch_Master b WHERE b.branch_id = :branchId")
		Branch_MasterDTO getBranch(String branchId);

	
	
	@Query(value = "SELECT Branch_Master_CBS_Branch_Name " +
	        "FROM Branch_Master " +
	        "WHERE Branch_Master_Cersai_Id = :cersaiId", nativeQuery = true)
	List<String> checkCersaiId(String cersaiId);
	
	


@Modifying
@Transactional
@Query(value = "INSERT INTO Branch_Master (Branch_Master_Branch_Name,  Branch_Master_CBS_Branch_Id, " +
               "Branch_Master_CBS_Branch_Name, Branch_Master_Cersai_Id, Log_time) " +
               "VALUES (:branchName,  :cbsBranchId, :cbsBranchName, :cersaiId, :logTime)", nativeQuery = true)
String AddBranch(String branchName, String cbsBranchId, String cbsBranchName, String cersaiId, java.sql.Timestamp logTime);


@Modifying
@Transactional
@Query(value = "INSERT INTO Branch_Master (Branch_Master_Branch_Name, Branch_Master_CBS_Branch_Id, " +
               "Branch_Master_CBS_Branch_Name, Branch_Master_Cersai_Id, Log_time) " +
               "VALUES (:branchName, :branchId, :branchName, :cersaiId, :logTime)", nativeQuery = true)
int AddBranch(String branchName, String branchId, String cersaiId, Timestamp logTime);


@Modifying
@Transactional
@Query(value = "UPDATE Branch_Master SET " +
               "Branch_Master_CBS_Branch_Id = :branchId, " +
               "Branch_Master_Cersai_Id = :cersaiId, " +
               "Log_time = :logTime " +
               "WHERE Branch_Master_CBS_Branch_Id = :existbranchid", nativeQuery = true)
int UpdateBranch(String branchId, String cersaiId, Timestamp logTime,String existbranchid);


@Modifying
@Transactional
@Query(value = "UPDATE Branch_Master SET " +
               "Branch_Master_IS_DELETED = 'Y', " +
               "Log_time = :timestamp " +
               "WHERE Branch_Master_CBS_Branch_Id = :branchId", nativeQuery = true)
int deletebranch(String branchId, Timestamp timestamp);

@Modifying
@Transactional
@Query(value = "UPDATE Branch_Master SET " +
               "Branch_Master_IS_DELETED = 'N', " +
               "Log_time = :timestamp " +
               "WHERE Branch_Master_CBS_Branch_Id = :branchId", nativeQuery = true)
int updatedeletebranch(String branchId, Timestamp timestamp);

@Query(value="select *  from Branch_Master b where b.Branch_Master_IS_DELETED='Y'", nativeQuery=true)
List<Branch_Master> getdeletedBranch();



@Query(value = "SELECT Branch_Master_CBS_Branch_Name " +
        "FROM Branch_Master " +
        "WHERE Branch_Master_CBS_Branch_Id = :branchId ", nativeQuery = true)
List<String> checkbranchId(String branchId);
}
