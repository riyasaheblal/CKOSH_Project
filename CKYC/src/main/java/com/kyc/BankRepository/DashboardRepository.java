package com.kyc.BankRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kyc.Bankentity.outh_master;

@Repository
public interface DashboardRepository extends JpaRepository<outh_master, Integer>{
	 
    @Query(value = "SELECT get_dashboard(:branchCode, :roleId, :userName)", nativeQuery = true)
    String callMyFunction(@Param("branchCode") int branchCode,
                          @Param("roleId") int roleId,
                          @Param("userName") String userName);
    
    
    
    @Query(value = """
			SELECT
			    COUNT(CASE WHEN c.status = 6 THEN 1 END) AS lapsedrecord,
			    COUNT(CASE WHEN c.status = 7 THEN 1 END) AS probablematch,
			    COUNT(CASE WHEN c.status = 9 THEN 1 END) AS failedrecord,
			    COUNT(CASE WHEN c.status = 5 THEN 1 END) AS batches,
			    COUNT(CASE WHEN c.status = 11 THEN 1 END) AS deletedRecord
			FROM ckyc_data c
			INNER JOIN User_Master u ON c.branch_id = u.User_Master_Branch
			WHERE u.User_Master_Branch = :branchCode
			  AND u.User_Master_Role = :roleId
			  AND u.User_Master_User_Name = :userName
			""", nativeQuery = true)
	List<Object[]> getDashboardCounts(@Param("branchCode") int branchCode, @Param("roleId") int roleId,
			@Param("userName") String userName);

	@Query(value = """
			SELECT
			    COUNT(CASE WHEN legal_type = 'M' AND c.status = 6 THEN 1 END) AS legallapsedrecord,
			    COUNT(CASE WHEN legal_type = 'M' AND c.status = 7 THEN 1 END) AS legalprobablematch,
			    COUNT(CASE WHEN legal_type = 'M' AND c.status = 9 THEN 1 END) AS legalfailedrecord,
			     COUNT(CASE WHEN legal_type = 'M' AND c.status = 11 THEN 1 END) AS legaldeletedRecord
            FROM ckyc_data_relatedcustomer c
			INNER JOIN User_Master u ON c.branch_id = u.User_Master_Branch
			WHERE u.User_Master_Branch = :branchCode
			  AND u.User_Master_Role = :roleId
			  AND u.User_Master_User_Name = :userName
			""", nativeQuery = true)
	List<Object[]> getDashboardCountsLegal(@Param("branchCode") int branchCode, @Param("roleId") int roleId,
			@Param("userName") String userName);

	@Query(value = """
			SELECT
			    COUNT(CASE WHEN c.status = 6 THEN 1 END) AS lapsedrecord,
			    COUNT(CASE WHEN c.status = 7 THEN 1 END) AS probablematch,
			    COUNT(CASE WHEN c.status = 9 THEN 1 END) AS failedrecord,
			    COUNT(CASE WHEN c.status = 5 THEN 1 END) AS batches,
			    COUNT(CASE WHEN c.status = 11 THEN 1 END) AS deletedRecord
			FROM ckyc_data c
			 """, nativeQuery = true)
	List<Object[]> getDashboardCountsWinthoutBranch();
	
	
	@Query(value = """
			SELECT
			    COUNT(CASE WHEN legal_type = 'M' AND c.status = 6 THEN 1 END) AS legallapsedrecord,
			    COUNT(CASE WHEN legal_type = 'M' AND c.status = 7 THEN 1 END) AS legalprobablematch,
			    COUNT(CASE WHEN legal_type = 'M' AND c.status = 9 THEN 1 END) AS legalfailedrecord,
			    COUNT(CASE WHEN legal_type = 'M' AND c.status = 11 THEN 1 END) AS legaldeletedRecord
			FROM ckyc_data_relatedcustomer c
			 """, nativeQuery = true)
	List<Object[]> getDashboardCountsWinthoutBranchLegal();
}
