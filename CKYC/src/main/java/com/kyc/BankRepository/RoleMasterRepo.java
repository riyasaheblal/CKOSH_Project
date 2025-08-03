package com.kyc.BankRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.kyc.Bankentity.RoleMaster;

@Repository
public interface RoleMasterRepo extends JpaRepository<RoleMaster, Integer> {

    // JPQL uses Java field names, not column names — must match exactly
    @Query("SELECT r FROM RoleMaster r WHERE r.Role_Master_Role_Name = :roleName")
    RoleMaster findByRoleName(@Param("roleName") String roleName);
    
    @Query("SELECT r FROM RoleMaster r WHERE r.idRole_Master = :roleid")
    RoleMaster findByRoleId(@Param("roleid") Integer roleid);

}
