package model;

import java.io.Serializable;
import java.util.Date;

public class Ticket implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String customerName;
    private String customerAddress;
    private float price;
    private Date purchasedDate;
    private int numberOfSeats;
    private int venueId;
    private String venueName;
    
    // Constructors
    public Ticket() {
    }
    
    public Ticket(int id) {
        this.id = id;
    }
    
    // Full constructor
    public Ticket(int id, String customerName, String customerAddress, float price, 
                 Date purchasedDate, int numberOfSeats, int venueId, String venueName) {
        this.id = id;
        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.price = price;
        this.purchasedDate = purchasedDate;
        this.numberOfSeats = numberOfSeats;
        this.venueId = venueId;
        this.venueName = venueName;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    public String getCustomerAddress() {
        return customerAddress;
    }
    
    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }
    
    public float getPrice() {
        return price;
    }
    
    public void setPrice(float price) {
        this.price = price;
    }
    
    public Date getPurchasedDate() {
        return purchasedDate;
    }
    
    public void setPurchasedDate(Date purchasedDate) {
        this.purchasedDate = purchasedDate;
    }
    
    public int getNumberOfSeats() {
        return numberOfSeats;
    }
    
    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }
    
    public int getVenueId() {
        return venueId;
    }
    
    public void setVenueId(int venueId) {
        this.venueId = venueId;
    }
    
    public String getVenueName() {
        return venueName;
    }
    
    public void setVenueName(String venueName) {
        this.venueName = venueName;
    }
}