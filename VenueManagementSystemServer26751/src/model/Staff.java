package model;

import java.io.Serializable;
import java.util.List;
import javax.persistence.*;

/**
 * Modified Staff class to be safely serializable across RMI
 * @author habiy
 */
@Entity
@Table(name = "Staff")
public class Staff implements Serializable {
    
    private static final long serialVersionUID = -3581839821966640147L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    
    @Column(name = "name")
    private String name;
    
    @Column(name = "email")
    private String email;
    
    @Column(name = "password")
    private String password;
    
    @Column(name = "role")
    private String role;
    
    // Add this method for safe serialization
    private Object writeReplace() {
        // Return a detached copy of this object
        Staff detached = new Staff();
        detached.id = this.id;
        detached.name = this.name;
        detached.email = this.email;
        detached.password = this.password;
        detached.role = this.role;
        return detached;
    }
    
    @ManyToMany
    @JoinTable(
        name = "staff_venue", 
        joinColumns = @JoinColumn(name = "staff_id"), 
        inverseJoinColumns = @JoinColumn(name = "venue_id")
    )
    private List<Venue> venues;
    
    // Constructors, getters and setters
    public Staff() {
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
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    public List<Venue> getVenues() {
        return venues;
    }

    public void setVenues(List<Venue> venues) {
        this.venues = venues;
    }
}