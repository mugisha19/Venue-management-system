package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class StaffDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String name;
    private String email;

    public StaffDTO(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public StaffDTO() {
    }

    public StaffDTO(int id) {
        this.id = id;
    }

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
    
    
    
}