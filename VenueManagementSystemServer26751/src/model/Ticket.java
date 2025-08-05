package model;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Entity
@Table(name = "tickets")
public class Ticket implements Serializable {
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(name = "customer_name")
    private String customerName;
    
    @Column(name = "customer_address")
    private String customerAddress;
    
    @Column(name = "price")
    private float price;
    
    @Column(name = "purchased_date")
    @Temporal(TemporalType.DATE)
    private Date purchasedDate;
    
    @Column(name = "number_of_seats")
    private int numberOfSeats;
    
    // Store the venue ID and name directly
    @Column(name = "venue_id")
    private int venueId;
    
    @Column(name = "venue_name")
    private String venueName;
    
    // Relationships (only used server-side)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "venue_id", insertable = false, updatable = false)
    private Venue venue;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "staff_id")
    private Staff staff;
    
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
    
    public Venue getVenue() {
        return venue;
    }
    
    public void setVenue(Venue venue) {
        this.venue = venue;
        if (venue != null) {
            this.venueId = venue.getId();
            this.venueName = venue.getName();
        }
    }
    
    public Staff getStaff() {
        return staff;
    }
    
    public void setStaff(Staff staff) {
        this.staff = staff;
    }
    
    // For debugging
    @Override
    public String toString() {
        return "Ticket{id=" + id + ", customerName=" + customerName + 
               ", venue=" + venueName + " (id=" + venueId + ")}";
    }
}