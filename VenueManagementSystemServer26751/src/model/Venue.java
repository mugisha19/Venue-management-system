/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.io.Serializable;
import java.util.Date;
import java.util.*;
import javax.persistence.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;

/**
 *
 * @author habiy
 */
@Entity
public class Venue implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String type;
    private String name;
    private String description;
    private int capacity;

    @Temporal(TemporalType.DATE)
    private Date date;

    private String location;
    private float price;
    private int takenSeats;

    @OneToMany(mappedBy = "venue", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Ticket> tickets;

    @ManyToMany(mappedBy = "venues", fetch = FetchType.EAGER)  // Fixed 'mappedBy' here
    private List<Staff> staffList;

    public Venue() {
    }

    public Venue(int id) {
        this.id = id;
    }

    public Venue(int id, String type, String name, String description, int capacity, Date date, String location, float price, int takenSeats, List<Ticket> tickets, List<Staff> staffList) {
        this.id = id;
        this.type = type;
        this.name = name;
        this.description = description;
        this.capacity = capacity;
        this.date = date;
        this.location = location;
        this.price = price;
        this.takenSeats = takenSeats;
        this.tickets = tickets;
        this.staffList = staffList;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public int getTakenSeats() {
        return takenSeats;
    }

    public void setTakenSeats(int takenSeats) {
        this.takenSeats = takenSeats;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }

    public List<Staff> getStaffList() {
        return staffList;
    }

    public void setStaffList(List<Staff> staffList) {
        this.staffList = staffList;
    }
   
}
