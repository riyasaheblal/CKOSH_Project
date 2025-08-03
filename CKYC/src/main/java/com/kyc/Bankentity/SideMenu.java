package com.kyc.Bankentity;

import jakarta.persistence.*;

@Entity
@Table(name="sideMenu")
public class SideMenu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;          // Primary key with auto-increment
    
    private int menuId;      // Represents the menuId
    
    private String menuName; // Represents the menuName
    
    private String role;     // Represents the role

    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMenuId() {
        return menuId;
    }

    public void setMenuId(int menuId) {
        this.menuId = menuId;
    }

    public String getMenuName() {
        return menuName;
    }

    public void setMenuName(String menuName) {
        this.menuName = menuName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

   
}

