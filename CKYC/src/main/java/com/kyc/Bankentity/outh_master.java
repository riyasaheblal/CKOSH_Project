package com.kyc.Bankentity;

import java.sql.Timestamp;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="outh_master")
public class outh_master {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String username;
	private String token;
	@Column(name="lastHit")
	private Timestamp lastHit;
	
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public outh_master(int id, String username, String token) {
		super();
		this.id = id;
		this.username = username;
		this.token = token;
	}
	public outh_master() {
		super();
		// TODO Auto-generated constructor stub
	}
	public outh_master(String username, String token, Timestamp lastHit) {
		super();
		this.username = username;
		this.token = token;
		this.lastHit = lastHit;
	}
	public Timestamp getLastHit() {
		return lastHit;
	}
	public void setLastHit(Timestamp lastHit) {
		this.lastHit = lastHit;
	}

}
