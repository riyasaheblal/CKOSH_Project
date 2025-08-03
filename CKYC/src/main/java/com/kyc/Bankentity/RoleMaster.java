package com.kyc.Bankentity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table(name="Role_Master")
@Entity
public class RoleMaster {
	@Id
    private Integer idRole_Master;
    private String Role_Master_Role_Name;
    
	public Integer getIdRole_Master() {
		return idRole_Master;
	}
	public void setIdRole_Master(Integer idRole_Master) {
		this.idRole_Master = idRole_Master;
	}
	public String getRole_Master_Role_Name() {
		return Role_Master_Role_Name;
	}
	public void setRole_Master_Role_Name(String role_Master_Role_Name) {
		Role_Master_Role_Name = role_Master_Role_Name;
	}
	public RoleMaster(Integer idRole_Master, String role_Master_Role_Name) {
		super();
		this.idRole_Master = idRole_Master;
		Role_Master_Role_Name = role_Master_Role_Name;
	}
	public RoleMaster() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

    
    
    
}