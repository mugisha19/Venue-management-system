package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class StaffDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String name;
    private String email;
    private String role;
    // Don't include password in DTO for security
    
    // Default constructor
    public StaffDTO() {
    }
    
    // Constructor to convert from Staff entity
    public StaffDTO(Staff staff) {
        this.id = staff.getId();
        this.name = staff.getName();
        this.email = staff.getEmail();
        this.role = staff.getRole();
    }
    
    // Static method to convert a list of Staff to a list of StaffDTO
    public static List<StaffDTO> fromStaffList(List<Staff> staffList) {
        List<StaffDTO> dtoList = new ArrayList<StaffDTO>();
        if (staffList != null) {
            for (Staff staff : staffList) {
                dtoList.add(new StaffDTO(staff));
            }
        }
        return dtoList;
    }
    
    // Getters and setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
}