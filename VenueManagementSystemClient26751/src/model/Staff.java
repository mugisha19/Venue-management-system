/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.io.*;
import java.util.List;

/**
 *
 * @author habiy
 */public class Staff implements Serializable {
//     private static final long serialVersionUID = -3581839821966640147L;
    private int id;

    private String name;
    private String email;
    private String role;
    private String password;

    private List<Ticket> tickets;

    private List<Venue> venues;

    public Staff() {
    }

    public Staff(int id) {
        this.id = id;
    }

    public Staff(int id, String name, String email, String role, String password, List<Ticket> tickets, List<Venue> venues) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.password = password;
        this.tickets = tickets;
        this.venues = venues;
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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }

    public List<Venue> getVenues() {
        return venues;
    }

    public void setVenues(List<Venue> venues) {
        this.venues = venues;
    }
    
    
}




